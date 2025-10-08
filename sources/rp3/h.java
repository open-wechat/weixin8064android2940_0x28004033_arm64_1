package rp3;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import oh5.f0;

/* loaded from: classes6.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f347700d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(y yVar) {
        super(1);
        this.f347700d = yVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        byte[] bytes;
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MMActivity context = this.f347700d.f347718a;
        kotlin.jvm.internal.o.g(context, "context");
        Uri uriB = i1.b(context, new r6(z7.a(it)));
        if (uriB == null) {
            m2.e("MicroMsg.QQShareUtil", "shareToQQ() called ".concat(it), null);
        } else {
            context.grantUriPermission("com.tencent.mobileqq", uriB, 1);
            String string = uriB.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            if (!x8.K0(string)) {
                try {
                    Charset charsetForName = Charset.forName(ProtocolPackage.ServerEncoding);
                    kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
                    bytes = string.getBytes(charsetForName);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                } catch (UnsupportedEncodingException e16) {
                    byte[] bytes2 = string.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
                    m2.e("MicroMsg.QQShareUtil", "getBytes fail, throw : %s", e16.getMessage());
                    bytes = bytes2;
                }
                string = Base64.encodeToString(bytes, 2);
                kotlin.jvm.internal.o.f(string, "encodeToString(...)");
            }
            String str = String.format("mqqapi://share/to_fri?file_type=news&share_id=1103188687&file_uri=%s&app_name=5b6u5L+h&req_type=NQ==&cflag=MQ==", Arrays.copyOf(new Object[]{string}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.putExtra("pkg_name", "com.tencent.mm");
            intent.setFlags(268435456);
            if (x8.I0(context, intent, true, false)) {
                try {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/utils/QQShareUtil", "shareToQZone", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/setting/ui/utils/QQShareUtil", "shareToQZone", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (ActivityNotFoundException e17) {
                    m2.n("MicroMsg.QQShareUtil", e17, "", new Object[0]);
                }
            }
        }
        return f0.f319900a;
    }
}
