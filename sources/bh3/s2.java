package bh3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.AttachDownloadPage;
import com.tencent.mm.plugin.qqmail.ui.MailAttachListLinearLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class s2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f16114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f16115e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f16116f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f16117g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MailAttachListLinearLayout f16118h;

    public s2(MailAttachListLinearLayout mailAttachListLinearLayout, String str, String str2, int i16, String str3) {
        this.f16118h = mailAttachListLinearLayout;
        this.f16114d = str;
        this.f16115e = str2;
        this.f16116f = i16;
        this.f16117g = str3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/MailAttachListLinearLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MailAttachListLinearLayout mailAttachListLinearLayout = this.f16118h;
        Intent intent = new Intent(mailAttachListLinearLayout.f145677d, (Class<?>) AttachDownloadPage.class);
        intent.putExtra("attach_name", this.f16114d);
        intent.putExtra("mail_id", mailAttachListLinearLayout.f145679f);
        intent.putExtra("attach_id", this.f16115e);
        intent.putExtra("total_size", this.f16116f);
        String str = this.f16117g;
        intent.putExtra("attach_url", str);
        mailAttachListLinearLayout.getClass();
        intent.putExtra("is_compress", str != null && str.contains("/cgi-bin/viewcompress"));
        intent.putExtra("is_preview", 1);
        intent.putExtra("qqmail_cookie", com.tencent.xweb.d.g().a(xg3.k0.c()));
        Context context = mailAttachListLinearLayout.f145677d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/qqmail/ui/MailAttachListLinearLayout$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/qqmail/ui/MailAttachListLinearLayout$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/MailAttachListLinearLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
