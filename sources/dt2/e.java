package dt2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.q;
import tw4.e1;

/* loaded from: classes.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e f215972d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_sns_publish_template_media_total_duration_seconds, 600);
        m2.j("MicroMsg.SnsTemplateExptConfig", "getPublishTemplateMediaTotalDurationLimitSeconds: " + iSa, null);
        if (j.f215983g / 1000 > iSa) {
            Context context = a3.f181960a;
            e1.S(context, context.getString(R.string.f48030fi4, Integer.valueOf(fi5.d.b(iSa / 60.0f))));
            z16 = false;
        } else {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
