package lp;

import com.tencent.mm.dynamicbackground.view.GameGLSurfaceView;

/* loaded from: classes9.dex */
public abstract class j implements n {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f298971a;

    public j(GameGLSurfaceView gameGLSurfaceView, int[] iArr) {
        int i16 = gameGLSurfaceView.f61794q;
        if (i16 == 2 || i16 == 3) {
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i17 = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i17);
            iArr2[i17] = 12352;
            if (gameGLSurfaceView.f61794q == 2) {
                iArr2[length] = 4;
            } else {
                iArr2[length] = 64;
            }
            iArr2[length + 1] = 12344;
            iArr = iArr2;
        }
        this.f298971a = iArr;
    }
}
