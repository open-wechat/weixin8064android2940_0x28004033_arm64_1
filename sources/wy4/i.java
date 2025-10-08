package wy4;

import com.tencent.mars.smc.IDKey;
import java.util.ArrayList;
import q51.o1;

/* loaded from: classes7.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f418167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f418168e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int[] f418169f;

    public i(j jVar, boolean z16, boolean z17, int[] iArr) {
        this.f418167d = z16;
        this.f418168e = z17;
        this.f418169f = iArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        boolean z16 = this.f418167d;
        int[] iArr = this.f418169f;
        if (!z16) {
            if (iArr[0] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 20, iArr[0]));
            }
            if (iArr[1] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 21, iArr[1]));
            }
            if (iArr[2] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 22, iArr[2]));
            }
            if (iArr[3] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 23, iArr[3]));
            }
            if (iArr[4] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 24, iArr[4]));
            }
            arrayList.add(new IDKey(o1.CTRL_INDEX, 39, 1));
        } else if (this.f418168e) {
            if (iArr[0] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 40, iArr[0]));
            }
            if (iArr[1] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 41, iArr[1]));
            }
            if (iArr[2] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 42, iArr[2]));
            }
            if (iArr[3] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 43, iArr[3]));
            }
            if (iArr[4] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 44, iArr[4]));
            }
            arrayList.add(new IDKey(o1.CTRL_INDEX, 59, 1));
        } else {
            if (iArr[0] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 0, iArr[0]));
            }
            if (iArr[1] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 1, iArr[1]));
            }
            if (iArr[2] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 2, iArr[2]));
            }
            if (iArr[3] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 3, iArr[3]));
            }
            if (iArr[4] > 0) {
                arrayList.add(new IDKey(o1.CTRL_INDEX, 4, iArr[4]));
            }
            arrayList.add(new IDKey(o1.CTRL_INDEX, 19, 1));
        }
        ql3.f.INSTANCE.b(arrayList, true);
    }
}
