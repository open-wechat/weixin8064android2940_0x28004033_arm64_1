package gh4;

import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wear.model.a0;
import com.tencent.mm.plugin.wear.model.b0;
import com.tencent.mm.plugin.wear.model.c0;
import com.tencent.mm.plugin.wear.model.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x9;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import javax.crypto.NoSuchPaddingException;
import nt0.n8;
import wq4.fw6;

/* loaded from: classes10.dex */
public class j extends b {

    /* renamed from: d, reason: collision with root package name */
    public final String f247221d;

    /* renamed from: e, reason: collision with root package name */
    public final int f247222e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f247223f;

    public j(String str, int i16, boolean z16, boolean z17) {
        this.f247221d = str;
        this.f247222e = i16;
        this.f247223f = z17;
    }

    @Override // gh4.d
    public String b() {
        return "WearNotificationCreateTask";
    }

    @Override // gh4.c
    public void c() throws NoSuchPaddingException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, InvalidKeyException {
        String str;
        a0 a0VarA = com.tencent.mm.plugin.wear.model.g.ma().a(this.f247221d);
        ArrayList arrayList = new ArrayList();
        int i16 = this.f247222e - a0VarA.f171376d;
        if (i16 < 0) {
            i16 = 0;
        }
        Iterator it = ((ArrayList) ((k8) n8.b().v()).G6(this.f247221d, i16)).iterator();
        while (it.hasNext()) {
            i8 i8Var = (i8) it.next();
            if (true ^ i8Var.Y2()) {
                arrayList.add(i8Var);
            }
        }
        m2.j("MicroMsg.WearNotificationCreateTask", "receiveUnreadMsgList.size=%d", Integer.valueOf(arrayList.size()));
        if (arrayList.size() == 0) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            i8 i8Var2 = (i8) it5.next();
            stringBuffer.append(i8Var2.getMsgId());
            stringBuffer.append(i8Var2.V0());
            stringBuffer.append(i8Var2.j());
            stringBuffer.append(i8Var2.getType());
            stringBuffer.append(i8Var2.getCreateTime());
        }
        String strA = z2.a(stringBuffer.toString());
        if (a0VarA.f171375c.equals(strA)) {
            m2.j("MicroMsg.WearNotificationCreateTask", "same md5, not to update", null);
            return;
        }
        a0VarA.f171375c = strA;
        fw6 fw6Var = new fw6();
        fw6Var.f399455d = a0VarA.f171374b;
        String str2 = a0VarA.f171373a;
        fw6Var.f399456e = str2;
        fw6Var.f399457f = c0.b(str2);
        String str3 = a0VarA.f171373a;
        arrayList.size();
        StringBuffer stringBuffer2 = new StringBuffer();
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            i8 i8Var3 = (i8) arrayList.get(size);
            if (d3.E4(str3)) {
                str = String.format(a3.f181960a.getString(R.string.hb8), c0.b(d(str3, i8Var3)), '\u200b', c0.e(i8Var3).f395960f);
            } else {
                str = String.format(a3.f181960a.getString(R.string.hb9), c0.e(i8Var3).f395960f);
            }
            stringBuffer2.append(str);
            stringBuffer2.append("\u200b\u200b");
        }
        fw6Var.f399458g = stringBuffer2.toString().trim();
        fw6Var.f399459h = this.f247222e;
        fw6Var.f399462n = this.f247223f;
        fw6Var.f399461m = !x9.a();
        Bitmap bitmapC = c0.c(a0VarA.f171373a);
        if (bitmapC != null) {
            fw6Var.f399460i = new com.tencent.mm.protobuf.g(c0.a(bitmapC));
        }
        try {
            com.tencent.mm.plugin.wear.model.g.sa().b(20003, fw6Var.toByteArray(), true);
        } catch (IOException unused) {
        }
        b0 b0VarMa = com.tencent.mm.plugin.wear.model.g.ma();
        synchronized (b0VarMa) {
            m2.j("MicroMsg.Wear.WearNotificationMap", "update notification=%s", a0VarA);
            b0VarMa.f171380a.put(a0VarA.f171373a, a0VarA);
        }
        b0 b0VarMa2 = com.tencent.mm.plugin.wear.model.g.ma();
        String str4 = this.f247221d;
        synchronized (b0VarMa2) {
            if (b0VarMa2.f171380a.containsKey(str4)) {
                a0 a0Var = (a0) b0VarMa2.f171380a.get(str4);
                a0Var.f171377e = z.SHOWING;
                m2.j("MicroMsg.Wear.WearNotificationMap", "Update showing success, notification=%s", a0Var);
            }
        }
        dh4.a.b(6, 0);
        dh4.a.a(1);
    }
}
