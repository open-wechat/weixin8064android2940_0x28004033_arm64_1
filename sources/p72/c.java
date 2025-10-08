package p72;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.cn1;
import wq4.ny4;

/* loaded from: classes.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f325587d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f325588e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cn1 f325589f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Bitmap bitmap, boolean z16, cn1 cn1Var, Continuation continuation) {
        super(2, continuation);
        this.f325587d = bitmap;
        this.f325588e = z16;
        this.f325589f = cn1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f325587d, this.f325588e, this.f325589f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Bitmap bitmap = this.f325587d;
        float width = bitmap.getWidth() / bitmap.getHeight();
        boolean z16 = this.f325588e;
        if (!z16) {
            cn1 cn1Var = this.f325589f;
            if (((ny4) cn1Var.getCustom(8)) != null && ((ny4) cn1Var.getCustom(9)) != null) {
                ny4 ny4Var = (ny4) cn1Var.getCustom(9);
                float f16 = ny4Var != null ? ny4Var.getFloat(0) : 0.0f;
                ny4 ny4Var2 = (ny4) cn1Var.getCustom(8);
                if (f16 - (ny4Var2 != null ? ny4Var2.getFloat(0) : 0.0f) > 0.0f) {
                    ny4 ny4Var3 = (ny4) cn1Var.getCustom(9);
                    float f17 = ny4Var3 != null ? ny4Var3.getFloat(1) : 0.0f;
                    ny4 ny4Var4 = (ny4) cn1Var.getCustom(8);
                    if (f17 - (ny4Var4 != null ? ny4Var4.getFloat(1) : 0.0f) > 0.0f && cn1Var.getInteger(13) != 0 && cn1Var.getInteger(14) != 0 && Math.abs((cn1Var.getInteger(14) / cn1Var.getInteger(13)) - width) < width * 0.1d) {
                        ny4 ny4Var5 = (ny4) cn1Var.getCustom(9);
                        float f18 = ny4Var5 != null ? ny4Var5.getFloat(0) : 0.0f;
                        ny4 ny4Var6 = (ny4) cn1Var.getCustom(8);
                        float f19 = (f18 - (ny4Var6 != null ? ny4Var6.getFloat(0) : 0.0f)) * bitmap.getWidth();
                        ny4 ny4Var7 = (ny4) cn1Var.getCustom(8);
                        float f26 = (ny4Var7 != null ? ny4Var7.getFloat(0) : 0.0f) * bitmap.getWidth();
                        ny4 ny4Var8 = (ny4) cn1Var.getCustom(9);
                        float f27 = ny4Var8 != null ? ny4Var8.getFloat(1) : 0.0f;
                        ny4 ny4Var9 = (ny4) cn1Var.getCustom(8);
                        float f28 = (f27 - (ny4Var9 != null ? ny4Var9.getFloat(1) : 0.0f)) * bitmap.getHeight();
                        ny4 ny4Var10 = (ny4) cn1Var.getCustom(9);
                        return new int[]{(int) f26, (int) f19, (int) ((1.0f - (ny4Var10 != null ? ny4Var10.getFloat(1) : 0.0f)) * bitmap.getHeight()), (int) f28};
                    }
                }
            }
        }
        if (!z16) {
            if (!(width == 1.7777778f)) {
                if (!(width == 0.5625f)) {
                    if (bitmap.getWidth() > bitmap.getHeight()) {
                        if (width < 1.7777778f) {
                            int width2 = bitmap.getWidth();
                            int i16 = (int) (width2 / 1.7777778f);
                            return new int[]{0, width2, (bitmap.getHeight() - i16) / 2, i16};
                        }
                        int height = bitmap.getHeight();
                        int i17 = (int) (height * 1.7777778f);
                        return new int[]{(bitmap.getWidth() - i17) / 2, i17, 0, height};
                    }
                    if (width < 0.5625f) {
                        int width3 = bitmap.getWidth();
                        int i18 = (int) (width3 / 0.5625f);
                        return new int[]{0, width3, (bitmap.getHeight() - i18) / 2, i18};
                    }
                    int height2 = bitmap.getHeight();
                    int i19 = (int) (height2 * 0.5625f);
                    return new int[]{(bitmap.getWidth() - i19) / 2, i19, 0, height2};
                }
            }
        }
        return new int[]{0, bitmap.getWidth(), 0, bitmap.getHeight()};
    }
}
