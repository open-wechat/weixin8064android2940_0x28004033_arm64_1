package xs0;

import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.mj_template.sns.compose.widget.j5;
import com.tencent.mm.mj_template.sns.compose.widget.l5;
import j1.d5;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ky5;

/* loaded from: classes6.dex */
public final class r2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ls0.b0 f427459d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f427460e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v2 f427461f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(ls0.b0 b0Var, String str, v2 v2Var, Continuation continuation) {
        super(2, continuation);
        this.f427459d = b0Var;
        this.f427460e = str;
        this.f427461f = v2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r2(this.f427459d, this.f427460e, this.f427461f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        r2 r2Var = (r2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        String str;
        Object next;
        d5 d5Var;
        d5 d5Var2;
        MJMusicInfo mJMusicInfo;
        String musicID;
        d5 d5Var3;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("performPostAsync: templateId:");
        ls0.b0 b0Var = this.f427459d;
        sb6.append(b0Var.f299447c);
        sb6.append(", workId=");
        String str2 = this.f427460e;
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.TemplateControlUIC", sb6.toString(), null);
        v2 v2Var = this.f427461f;
        AppCompatActivity context = v2Var.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        lp1.g.f299044a.i("SnsTemplate", "installMiaojian", Integer.valueOf(kk3.c.f290903a.b(context, "com.tencent.phoenix", "A24DC0755072F64C480DC06DCD3412BF") ? 1 : 2));
        AppCompatActivity activity = v2Var.getActivity();
        Intent intent = new Intent();
        intent.putExtra("key_export_video_path", b0Var.f299445a);
        intent.putExtra("key_export_video_cover_path", b0Var.f299446b);
        intent.putExtra("key_export_background_task_id", str2);
        v2Var.getClass();
        ky5 ky5Var = new ky5();
        ky5Var.f403604d = "miaojian";
        l5 l5Var = v2Var.b4().f65978r;
        String str3 = "";
        if (l5Var == null || (str = l5Var.f65955a) == null) {
            str = "";
        }
        ky5Var.f403605e = str;
        String str4 = b0Var.f299449e;
        if (str4 == null) {
            str4 = "";
        }
        ky5Var.f403609i = str4;
        String str5 = b0Var.f299450f;
        if (str5 == null) {
            str5 = "";
        }
        ky5Var.f403610m = str5;
        Iterator it = v2Var.b4().b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((l5) next).f65955a, v2Var.b4().a())) {
                break;
            }
        }
        l5 l5Var2 = (l5) next;
        Integer numValueOf = l5Var2 != null ? Integer.valueOf(v2Var.b4().b().indexOf(l5Var2)) : null;
        lp1.f fVar = lp1.g.f299044a;
        int i16 = 0;
        fVar.i("SnsPublishProcess", "egLocation", Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
        String templateId = ky5Var.f403605e;
        kotlin.jvm.internal.o.f(templateId, "templateId");
        fVar.i("SnsPublishProcess", "egID", templateId);
        es0.b1 b1Var = v2Var.f427301m;
        if ((b1Var == null || (d5Var3 = b1Var.f223353d) == null || ((Boolean) d5Var3.getValue()).booleanValue()) ? false : true) {
            es0.b1 b1Var2 = v2Var.f427301m;
            if (b1Var2 != null && (d5Var2 = b1Var2.f223351b) != null && (mJMusicInfo = (MJMusicInfo) d5Var2.getValue()) != null && (musicID = mJMusicInfo.getMusicID()) != null) {
                str3 = musicID;
            }
            ky5Var.f403606f = str3;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.TemplateControlUIC", "fillSnsVideoTemplate has music id " + ky5Var.f403606f, null);
            String musicId = ky5Var.f403606f;
            kotlin.jvm.internal.o.f(musicId, "musicId");
            fVar.i("SnsPublishProcess", "musicID", musicId);
        }
        es0.b1 b1Var3 = v2Var.f427301m;
        if (b1Var3 != null && (d5Var = b1Var3.f223354e) != null && ((Boolean) d5Var.getValue()).booleanValue()) {
            i16 = 1;
        }
        fVar.i("SnsPublishProcess", "ifVoice", Integer.valueOf(i16 ^ 1));
        j5 j5Var = l5Var instanceof j5 ? (j5) l5Var : null;
        if (j5Var != null) {
            ky5Var.f403608h = j5Var.f65906g;
            ky5Var.f403607g = j5Var.f65907h;
        }
        intent.putExtra("key_video_template_info", ky5Var.toByteArray());
        activity.setResult(-1, intent);
        activity.finish();
        return oh5.f0.f319900a;
    }
}
