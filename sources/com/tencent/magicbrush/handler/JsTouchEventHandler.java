package com.tencent.magicbrush.handler;

import android.view.MotionEvent;
import hg.i;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Iterator;
import java.util.List;
import jg.c;
import jg.d;

/* loaded from: classes8.dex */
public class JsTouchEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public IntBuffer f30070a;

    /* renamed from: b, reason: collision with root package name */
    public FloatBuffer f30071b;

    /* renamed from: c, reason: collision with root package name */
    public final d f30072c = new d(this);

    public JsTouchEventHandler() {
        b(10);
    }

    private native long nativeCreateTouchEvent(int i16, int i17, int i18, IntBuffer intBuffer, FloatBuffer floatBuffer, long j16);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeFreeTouchEvent(long j16);

    public final void b(int i16) {
        int iCapacity;
        IntBuffer intBuffer = this.f30070a;
        if (intBuffer != null && intBuffer.capacity() >= i16) {
            this.f30070a.clear();
            this.f30071b.clear();
            return;
        }
        IntBuffer intBuffer2 = this.f30070a;
        if (intBuffer2 != null) {
            iCapacity = intBuffer2.capacity();
            while (iCapacity < i16) {
                iCapacity *= 2;
            }
        } else {
            iCapacity = i16;
        }
        Object[] objArr = new Object[3];
        IntBuffer intBuffer3 = this.f30070a;
        objArr[0] = Integer.valueOf(intBuffer3 == null ? 0 : intBuffer3.capacity());
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(iCapacity);
        i.b("MicroMsg.JsTouchEventHandler", "Should Create A New Buffer, Current = [%d], Request = [%d], ShouldBe = [%d]", objArr);
        this.f30070a = ByteBuffer.allocateDirect(iCapacity * 4).order(ByteOrder.nativeOrder()).asIntBuffer();
        this.f30071b = ByteBuffer.allocateDirect(iCapacity * 2 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    public long c(int i16, int i17, long j16, List list, float f16) {
        b(list.size());
        int iE = e(i16);
        if (iE == -1) {
            return 0L;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            this.f30070a.put(cVar.f279773a);
            this.f30071b.put(cVar.f279774b / f16);
            this.f30071b.put(cVar.f279775c / f16);
        }
        return nativeCreateTouchEvent(iE, iE == 1 ? -1 : i17, list.size(), this.f30070a, this.f30071b, j16);
    }

    public long d(MotionEvent motionEvent, float f16, boolean z16) {
        b(motionEvent.getPointerCount());
        int iE = e(motionEvent.getActionMasked());
        if (iE == -1) {
            return 0L;
        }
        int pointerCount = motionEvent.getPointerCount();
        int i16 = 0;
        while (i16 < pointerCount) {
            this.f30070a.put(motionEvent.getPointerId(i16));
            if (z16) {
                this.f30071b.put((i16 == 0 ? motionEvent.getRawX() : motionEvent.getX(i16) + (motionEvent.getRawX() - motionEvent.getX())) / f16);
                this.f30071b.put((i16 == 0 ? motionEvent.getRawY() : motionEvent.getY(i16) + (motionEvent.getRawY() - motionEvent.getY())) / f16);
            } else {
                this.f30071b.put(motionEvent.getX(i16) / f16);
                this.f30071b.put(motionEvent.getY(i16) / f16);
            }
            i16++;
        }
        return nativeCreateTouchEvent(e(motionEvent.getActionMasked()), iE != 1 ? motionEvent.getActionIndex() : -1, pointerCount, this.f30070a, this.f30071b, motionEvent.getEventTime());
    }

    public final int e(int i16) {
        if (i16 == 0) {
            return 0;
        }
        int i17 = 1;
        if (i16 != 1) {
            if (i16 != 2) {
                i17 = 3;
                if (i16 != 3) {
                    if (i16 == 5) {
                        return 0;
                    }
                    if (i16 != 6) {
                        return -1;
                    }
                }
            }
            return i17;
        }
        return 2;
    }
}
