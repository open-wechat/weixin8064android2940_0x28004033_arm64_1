package a04;

import android.content.Intent;
import com.tencent.mm.autogen.events.SnsJumpReportEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.p2;
import dl.bw;
import i40.f0;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import oq4.l;

/* loaded from: classes4.dex */
public final class a implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsJumpReportEvent f97a;

    public a(SnsJumpReportEvent snsJumpReportEvent) {
        this.f97a = snsJumpReportEvent;
    }

    @Override // i40.f0
    public void fail() {
        SnsMethodCalculate.markStartTimeMs("fail", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$reportJumperListener$1$callback$1");
        Intent intent = new Intent();
        bw bwVar = this.f97a.f52161g;
        long j16 = bwVar.f212448b;
        String str = bwVar.f212447a;
        m2.j("MicroMsg.TimelineItemClickEventCenter", "expose id " + j16 + ' ' + str, null);
        intent.putExtra("k_expose_msg_id", j16);
        intent.putExtra("k_username", str);
        intent.putExtra("showShare", false);
        String KExposeH5Url = p2.f196340a;
        o.f(KExposeH5Url, "KExposeH5Url");
        String str2 = String.format(KExposeH5Url, Arrays.copyOf(new Object[]{33}, 1));
        o.f(str2, "format(...)");
        intent.putExtra("rawUrl", str2);
        l.j(b.a(), "webview", ".ui.tools.WebViewUI", intent, null);
        SnsMethodCalculate.markEndTimeMs("fail", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$reportJumperListener$1$callback$1");
    }

    @Override // i40.f0
    public void success() {
        SnsMethodCalculate.markStartTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$reportJumperListener$1$callback$1");
        m2.j("MicroMsg.TimelineItemClickEventCenter", "OpenLiteApp success", null);
        SnsMethodCalculate.markEndTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$reportJumperListener$1$callback$1");
    }
}
