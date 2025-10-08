package az3;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsRepostEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import kotlin.jvm.internal.o;
import tw4.e1;
import x90.u;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a */
    public static final c f10471a = new c();

    /* renamed from: b */
    public static SnsInfo f10472b;

    /* renamed from: c */
    public static e f10473c;

    /* renamed from: d */
    public static boolean f10474d;

    public static final void a(c cVar, String str) {
        SnsMethodCalculate.markStartTimeMs("access$postAgainBySecurityPass", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("postAgainBySecurityPass", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        m2.j("MicroMsg.ImproveSnsSecurityPassFooterHelper", "postAgainBySecurityPass >> " + str, null);
        SnsRepostEvent snsRepostEvent = new SnsRepostEvent();
        snsRepostEvent.f52176g.f213957a = str;
        snsRepostEvent.e();
        SnsMethodCalculate.markEndTimeMs("postAgainBySecurityPass", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        SnsMethodCalculate.markEndTimeMs("access$postAgainBySecurityPass", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v3, types: [android.view.View] */
    public final View b(Context context, String localId, ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("dealSpanText", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        o.g(context, "context");
        o.g(localId, "localId");
        m2.j("MicroMsg.ImproveSnsSecurityPassFooterHelper", "dealSpanText >> " + context + ' ' + localId, null);
        ViewGroup viewGroupInflate = viewGroup;
        if (viewGroup == null) {
            viewGroupInflate = ad.b(context).inflate(R.layout.dwz, (ViewGroup) null);
        }
        View viewFindViewById = viewGroupInflate.findViewById(R.id.s6x);
        o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        textView.setText("");
        textView.append(is4.a.r(context, R.string.n2c));
        String strR = is4.a.r(context, R.string.n2a);
        SpannableString spannableString = new SpannableString(strR);
        spannableString.setSpan(((w90.e) ((u) n0.c(u.class))).ga("", is4.a.d(context, R.color.vo), is4.a.d(context, R.color.BW_0_Alpha_0_2), false, new a(localId, viewGroupInflate)), 0, strR.length(), 17);
        textView.append(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SnsMethodCalculate.markEndTimeMs("dealSpanText", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        return viewGroupInflate;
    }

    public final void c(Context context, d dVar) {
        SnsMethodCalculate.markStartTimeMs("showRetryPostAlert", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        o.g(context, "context");
        StringBuilder sb6 = new StringBuilder("showRetryPostAlert ");
        SnsInfo snsInfo = f10472b;
        sb6.append(snsInfo != null ? snsInfo.getLocalid() : null);
        sb6.append(' ');
        sb6.append(f10474d);
        m2.j("MicroMsg.ImproveSnsSecurityPassFooterHelper", sb6.toString(), null);
        SnsInfo snsInfo2 = f10472b;
        if (f10474d && snsInfo2 != null) {
            e1.A(context, is4.a.r(context, R.string.n2b), "", is4.a.r(context, R.string.n2a), is4.a.r(context, R.string.sg), new b(snsInfo2, dVar), null, R.color.fp);
        }
        f10472b = null;
        f10474d = false;
        SnsMethodCalculate.markEndTimeMs("showRetryPostAlert", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
    }
}
