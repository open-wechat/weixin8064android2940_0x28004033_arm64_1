package tj2;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import d80.d2;
import e80.f1;
import e80.g1;
import e80.w0;
import gb0.z0;
import hb0.m0;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import q90.t4;
import r90.p4;

/* loaded from: classes4.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f365036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f365037e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f365037e = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f365037e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f365036d;
        a0 a0Var = this.f365037e;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            w0 w0Var = (w0) n0.c(w0.class);
            MMActivity mMActivity = a0Var.f364968d;
            boolean z16 = a0Var.d() == 1;
            a0Var.getClass();
            VideoTransPara videoTransParaFa = ((z0) ((m0) n0.c(m0.class))).fa();
            String strBa = ((rj2.p) ((w00.e) n0.c(w00.e.class))).Ba();
            String strL = im2.q.f271016a.l(strBa, String.valueOf(System.currentTimeMillis()));
            m2.j("PostMediaWidget", "record video path:%s thumb path:%s", strBa, strL);
            RecordConfigProvider recordConfigProviderF = RecordConfigProvider.f(strBa, strL, videoTransParaFa, videoTransParaFa.f66757h * 1000, 11);
            Boolean bool = Boolean.TRUE;
            recordConfigProviderF.f146469u = bool;
            recordConfigProviderF.M.putBoolean("key_edit_enable_emoji_search", true);
            ((t4) ((p4) n0.c(p4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("getSnsRecordVideoCompositionProvider", "com.tencent.mm.feature.sns.SnsFeatureService");
            com.tencent.mm.plugin.sns.statistics.d.f155086a.d(recordConfigProviderF);
            SnsMethodCalculate.markEndTimeMs("getSnsRecordVideoCompositionProvider", "com.tencent.mm.feature.sns.SnsFeatureService");
            UICustomParam uICustomParam = new UICustomParam((go.a) null);
            HashMap map = (HashMap) uICustomParam.f61692h;
            map.put("plugin_filter", bool);
            map.put("plugin_tip", bool);
            map.put("plugin_poi", bool);
            map.put("plugin_menu", bool);
            recordConfigProviderF.f146463o = uICustomParam;
            recordConfigProviderF.f146468t = Boolean.valueOf(z16);
            this.f365036d = 1;
            obj = ((d2) w0Var).aa(mMActivity, recordConfigProviderF, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        g1 g1Var = (g1) obj;
        f0 f0Var = f0.f319900a;
        if (g1Var != null && (i16 = g1Var.f219659b) == -1 && g1Var.f219660c == 0) {
            f1 f1VarA = g1Var.a();
            Intent intent = new Intent();
            if (g1Var.f219663f != null && f1VarA != null && (str = f1VarA.f219648b) != null) {
                ArrayList arrayList = new ArrayList();
                kotlin.jvm.internal.o.d(str);
                arrayList.add(str);
                if (f1VarA.a()) {
                    intent.putExtra("key_select_image_list", arrayList);
                } else {
                    intent.putExtra("key_select_video_list", arrayList);
                    intent.putExtra("video_thumb_path", f1VarA.f219649c);
                }
                a0Var.f364968d.triggerActivityResult(4387, i16, intent);
            }
        }
        return f0Var;
    }
}
