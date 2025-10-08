package bh3;

import com.tencent.mm.plugin.qqmail.ui.MailWebViewUI;
import java.util.Map;

/* loaded from: classes6.dex */
public class w2 extends ug3.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MailWebViewUI f16141a;

    public w2(MailWebViewUI mailWebViewUI) {
        this.f16141a = mailWebViewUI;
    }

    @Override // ug3.j
    public void b(int i16, String str) {
        this.f16141a.f145697g.post(new v2(this, str));
    }

    @Override // ug3.j
    public void d(String str, Map map) {
        this.f16141a.f145697g.post(new u2(this, str));
    }
}
