package kj3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.ListIterator;
import ph5.n0;
import wq4.i34;

/* loaded from: classes10.dex */
public final class m extends v {

    /* renamed from: p0 */
    public long f290650p0;

    private final long getLastLrcTime() {
        return getMusicDuration() > 0 ? getMusicDuration() : ((i34) n0.g0(getLyricsList())).f401312e + getLAST_INTERVAL();
    }

    private final long getMusicDuration() {
        t lyricsItem = getLyricsItem();
        if (lyricsItem != null) {
            return lyricsItem.f290658h;
        }
        return 0L;
    }

    @Override // jk3.s
    public boolean a(long j16) {
        this.f290650p0 = j16;
        while (this.f290650p0 > getLastLrcTime()) {
            this.f290650p0 -= getLastLrcTime();
        }
        return super.a(j16);
    }

    @Override // kj3.v
    public void e() {
        if (getCurIndex() < getLyricsList().size()) {
            long j16 = getLyricsList().get(getCurIndex()).f401312e;
            i34 i34Var = (i34) n0.Y(getLyricsList(), getCurIndex() + 1);
            long lastLrcTime = i34Var != null ? i34Var.f401312e : getLastLrcTime();
            long trans_time = getTRANS_TIME();
            long j17 = this.f290650p0 - j16;
            if (0 <= j17 && j17 <= trans_time) {
                setAlpha((int) ((255 * (r8 - j16)) / getTRANS_TIME()));
                return;
            }
            long trans_time2 = getTRANS_TIME();
            long j18 = this.f290650p0;
            long j19 = lastLrcTime - j18;
            if (0 <= j19 && j19 <= trans_time2) {
                setAlpha((int) (255 * ((lastLrcTime - j18) / getTRANS_TIME())));
            } else if (j18 - j16 <= getTRANS_TIME() || lastLrcTime - this.f290650p0 <= getTRANS_TIME()) {
                setAlpha(0);
            } else {
                setAlpha(255);
            }
        }
    }

    @Override // kj3.v
    public void k(long j16) {
        if (getWaveAlpha() < 255) {
            long trans_time = getTRANS_TIME();
            long j17 = this.f290650p0;
            long j18 = j17 - j16;
            boolean z16 = false;
            if (0 <= j18 && j18 <= trans_time) {
                z16 = true;
            }
            if (z16) {
                setWaveAlpha((int) ((255 * (j17 - j16)) / getTRANS_TIME()));
            } else if (j17 - j16 > getTRANS_TIME()) {
                setWaveAlpha(255);
            }
        }
    }

    @Override // kj3.v
    public void m() {
        int iNextIndex;
        if (getLyricsList().isEmpty()) {
            return;
        }
        ArrayList<i34> lyricsList = getLyricsList();
        ListIterator<i34> listIterator = lyricsList.listIterator(lyricsList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else {
                if (this.f290650p0 >= listIterator.previous().f401312e) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        setCurIndex(Math.max(0, iNextIndex));
    }

    @Override // kj3.v, kj3.n
    public lj3.a o(Matrix matrix) {
        if (getBitmapList().isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        for (Object obj : getLyricsList()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            i34 i34Var = (i34) obj;
            if (i16 < getBitmapList().size()) {
                Bitmap bitmap = getBitmapList().get(i16);
                kotlin.jvm.internal.o.f(bitmap, "get(...)");
                arrayList.add(new lj3.g(i34Var, bitmap));
            }
            i16 = i17;
        }
        Matrix matrix2 = new Matrix();
        matrix2.postConcat(getTouchTracker().f270595g);
        return new lj3.f(arrayList, matrix2, getMusicDuration());
    }

    @Override // kj3.v, android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        canvas.save();
        if (getViewMatrix() != null) {
            canvas.setMatrix(getViewMatrix());
        } else {
            canvas.setMatrix(getTouchTracker().f270595g);
        }
        if (isActivated()) {
            getFrameDrawable().draw(canvas);
        }
        m();
        d(canvas);
        if ((!getBitmapList().isEmpty()) && getCurIndex() < getBitmapList().size()) {
            e();
            getPaint().setAlpha(getAlpha());
            canvas.drawBitmap(getBitmapList().get(getCurIndex()), 0.0f, getLYRICS_VERTICAL_OFFSET(), getPaint());
        }
        canvas.restore();
        if (getNeedInvalidate()) {
            invalidate();
        }
    }

    public lj3.h r(t item) {
        kotlin.jvm.internal.o.g(item, "item");
        p(item.f290657g);
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        for (Object obj : getLyricsList()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            Bitmap bitmap = getBitmapList().get(i16);
            kotlin.jvm.internal.o.f(bitmap, "get(...)");
            arrayList.add(new lj3.g((i34) obj, bitmap));
            i16 = i17;
        }
        return new lj3.f(arrayList, item.f290590f, getMusicDuration());
    }
}
