package gu;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import com.tencent.pigeon.biz_base.BizMinimizeInfo;
import java.security.NoSuchAlgorithmException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.eg4;
import wq4.gx6;

/* loaded from: classes12.dex */
public final class o3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ eg4 f255993d;

    /* renamed from: e */
    public final /* synthetic */ BizMinimizeInfo f255994e;

    /* renamed from: f */
    public final /* synthetic */ FlutterBrandEcsPlugin f255995f;

    /* renamed from: g */
    public final /* synthetic */ gx6 f255996g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(eg4 eg4Var, BizMinimizeInfo bizMinimizeInfo, FlutterBrandEcsPlugin flutterBrandEcsPlugin, gx6 gx6Var, Continuation continuation) {
        super(2, continuation);
        this.f255993d = eg4Var;
        this.f255994e = bizMinimizeInfo;
        this.f255995f = flutterBrandEcsPlugin;
        this.f255996g = gx6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o3(this.f255993d, this.f255994e, this.f255995f, this.f255996g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException, NoSuchAlgorithmException {
        o3 o3Var = (o3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, NoSuchAlgorithmException {
        Bitmap bitmapC;
        byte[] bytes;
        FlutterBrandEcsPlugin flutterBrandEcsPlugin = this.f255995f;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ok1.a aVar2 = ok1.b.f320338a;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        BizMinimizeInfo bizMinimizeInfo = this.f255994e;
        Long itemShowType = bizMinimizeInfo.getItemShowType();
        int iLongValue = itemShowType != null ? (int) itemShowType.longValue() : 0;
        String userName = bizMinimizeInfo.getUserName();
        if (userName == null) {
            userName = "";
        }
        String title = bizMinimizeInfo.getTitle();
        this.f255993d.set(1, aVar2.a(context, iLongValue, userName, title != null ? title : ""));
        try {
            bitmapC = com.tencent.mm.sdk.platformtools.x.C(bizMinimizeInfo.getCoverImage());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(flutterBrandEcsPlugin.f62086d, e16, "onMinimizeArticle", new Object[0]);
            bitmapC = null;
        }
        byte[] byteArray = this.f255996g.toByteArray();
        String url = bizMinimizeInfo.getUrl();
        if (url != null) {
            bytes = url.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        String str = bizMinimizeInfo.getLocalId() + '_' + rj.k.g(bytes);
        com.tencent.mm.sdk.platformtools.m2.j(flutterBrandEcsPlugin.f62086d, "addTaskInfoByBitmap, id = " + str, null);
        ((com.tencent.mm.plugin.multitask.i1) ((com.tencent.mm.plugin.multitask.j0) bv4.n0.c(com.tencent.mm.plugin.multitask.j0.class))).da(str, 26, this.f255993d, bitmapC, byteArray, new e93.a(null, false, false, 7, null));
        return oh5.f0.f319900a;
    }
}
