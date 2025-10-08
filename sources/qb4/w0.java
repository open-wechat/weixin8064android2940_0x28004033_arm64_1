package qb4;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.text.TextUtils;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f335399d;

    /* renamed from: e */
    public final /* synthetic */ int f335400e;

    /* renamed from: f */
    public final /* synthetic */ MultiVideoPluginLayout f335401f;

    /* renamed from: g */
    public final /* synthetic */ lt2.f f335402g;

    /* renamed from: h */
    public final /* synthetic */ String[] f335403h;

    /* renamed from: i */
    public final /* synthetic */ CaptureDataManager$CaptureVideoNormalModel f335404i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(kotlin.jvm.internal.h0 h0Var, int i16, MultiVideoPluginLayout multiVideoPluginLayout, lt2.f fVar, String[] strArr, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        super(3);
        this.f335399d = h0Var;
        this.f335400e = i16;
        this.f335401f = multiVideoPluginLayout;
        this.f335402g = fVar;
        this.f335403h = strArr;
        this.f335404i = captureDataManager$CaptureVideoNormalModel;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        kotlin.jvm.internal.h0 h0Var;
        boolean z16;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        StringBuilder sb6 = new StringBuilder("photoEditItemContainer source:");
        kotlin.jvm.internal.h0 h0Var2 = this.f335399d;
        sb6.append((String) h0Var2.f292782d);
        sb6.append(" ret:");
        sb6.append(zBooleanValue);
        sb6.append(" result:");
        sb6.append(str);
        sb6.append(" index:");
        int i16 = this.f335400e;
        sb6.append(i16);
        sb6.append(' ');
        m2.j("MicroMsg.MultiVideoPluginLayout", sb6.toString(), null);
        String[] strArr = this.f335403h;
        MultiVideoPluginLayout multiVideoPluginLayout = this.f335401f;
        if (!zBooleanValue || str == null) {
            h0Var = h0Var2;
            z16 = false;
        } else {
            tb4.k0 multiPreviewPlugin = multiVideoPluginLayout.getMultiPreviewPlugin();
            com.tencent.mm.plugin.vlog.model.u0 u0Var = multiVideoPluginLayout.G;
            Object obj4 = u0Var.f165658d.get(i16);
            kotlin.jvm.internal.o.f(obj4, "get(...)");
            com.tencent.mm.plugin.vlog.model.y yVarD = multiPreviewPlugin.D((String) obj4);
            h0Var = h0Var2;
            z16 = false;
            y10.o0 o0VarA = this.f335402g.a(str, 1, new Matrix(yVarD.f165712a), new Rect(yVarD.f165713b), new Rect(yVarD.f165715d), new Rect(yVarD.f165714c));
            Bitmap bitmapD0 = com.tencent.mm.sdk.platformtools.x.d0(o0VarA.f428724b);
            Object obj5 = u0Var.f165658d.get(i16);
            kotlin.jvm.internal.o.f(obj5, "get(...)");
            Bitmap bitmapG = multiVideoPluginLayout.f165811r.G((String) obj5, is4.a.B(multiVideoPluginLayout.getContext()));
            if (bitmapG != null) {
                bitmapD0 = com.tencent.mm.sdk.platformtools.x.d(bitmapD0, bitmapG, multiVideoPluginLayout.getMultiPreviewPlugin().f363149g.getVisibilityRect());
            }
            Bitmap bitmap = bitmapD0;
            vc4.c cVar = vc4.c.f380935a;
            int i17 = multiVideoPluginLayout.f165806p;
            kotlin.jvm.internal.o.d(bitmap);
            cVar.e(0L, i17, bitmap, o0VarA.f428724b);
            cVar.d(str, o0VarA.f428724b);
            strArr[i16] = w6.i(o0VarA.f428724b, false);
            if (zBooleanValue2 || bitmapG != null) {
                kk3.c0 c0Var = kk3.c0.f290904a;
                String str2 = o0VarA.f428724b;
                if (!TextUtils.isEmpty(str2) && w6.k(str2)) {
                    ((rd5.t0) rd5.t0.f344539d).g(new kk3.r(str2));
                }
            }
        }
        int size = multiVideoPluginLayout.G.f165658d.size() - 1;
        CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = this.f335404i;
        if (i16 >= size) {
            fn0.b bVar = multiVideoPluginLayout.F;
            if ((bVar == null || !bVar.f231925c) ? z16 : true) {
                kk3.c0.f290904a.j(bVar != null ? bVar.f231932j : null);
            }
            captureDataManager$CaptureVideoNormalModel.f146452m.addAll(ph5.z.u0(strArr));
            gi3.e.f247261c.a(multiVideoPluginLayout.getContext(), captureDataManager$CaptureVideoNormalModel);
        } else {
            ArtistCacheManager.a().g((String) h0Var.f292782d);
            multiVideoPluginLayout.z(this.f335402g, strArr, captureDataManager$CaptureVideoNormalModel, i16 + 1);
        }
        return oh5.f0.f319900a;
    }
}
