package xq0;

import android.content.Context;
import com.tencent.maas.camerafun.MJRecordingFinishInfo;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.mm.R;
import com.tencent.mm.maas_api.MJMediaItem;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.platformtools.ExportFileUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f426760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cr0.j f426761e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426762f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(String str, cr0.j jVar, ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426760d = str;
        this.f426761e = jVar;
        this.f426762f = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u8(this.f426760d, this.f426761e, this.f426762f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IOException {
        u8 u8Var = (u8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        List arrayList;
        int i16;
        List<MJAssetInfo> list;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String strH = s63.d.h("mp4");
        n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((m70.g) b0Var).getClass();
        boolean z16 = ExportFileUtil.d(context, this.f426760d, strH, null) != null;
        zj0.h0 h0Var = (zj0.h0) bv4.n0.c(zj0.h0.class);
        MJRecordingFinishInfo mJRecordingFinishInfo = this.f426761e.f205493c;
        if (mJRecordingFinishInfo == null || (list = mJRecordingFinishInfo.f29336g) == null) {
            arrayList = ph5.p0.f327427d;
        } else {
            arrayList = new ArrayList();
            for (MJAssetInfo mJAssetInfo : list) {
                kotlin.jvm.internal.o.d(mJAssetInfo);
                MJMediaItem mJMediaItemA = zj0.j0.a(mJAssetInfo);
                if (mJMediaItemA != null) {
                    arrayList.add(mJMediaItemA);
                }
            }
        }
        ((js0.m0) h0Var).aa(arrayList);
        if (z16) {
            mt4.c.f(strH, com.tencent.mm.sdk.platformtools.a3.f181960a);
            i16 = R.string.o8q;
        } else {
            i16 = R.string.o8p;
        }
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426762f;
        tw4.u7.i(shootComposingPluginLayout.getContext(), shootComposingPluginLayout.getContext().getString(i16), 0);
        return oh5.f0.f319900a;
    }
}
