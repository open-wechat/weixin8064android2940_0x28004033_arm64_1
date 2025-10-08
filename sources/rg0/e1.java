package rg0;

import android.os.FileObserver;
import android.text.format.DateFormat;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/* loaded from: classes6.dex */
public class e1 extends FileObserver {

    /* renamed from: a */
    public final i1 f345487a;

    public e1(String str, i1 i1Var) {
        super(str, 3780);
        this.f345487a = i1Var;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i16, String str) {
        File file;
        Object[] objArr = new Object[2];
        StringBuffer stringBuffer = new StringBuffer();
        if ((i16 & 4) != 0) {
            stringBuffer.append("ATTRIB|");
        }
        if ((i16 & 512) != 0) {
            stringBuffer.append("DELETE|");
        }
        if ((i16 & 1024) != 0) {
            stringBuffer.append("DELETE_SELF|");
        }
        if ((i16 & 64) != 0) {
            stringBuffer.append("MOVED_FROM|");
        }
        if ((i16 & 128) != 0) {
            stringBuffer.append("MOVED_TO|");
        }
        if ((i16 & 2048) != 0) {
            stringBuffer.append("MOVE_SELF|");
        }
        stringBuffer.append(String.format("0x%x", Integer.valueOf(i16)));
        objArr[0] = stringBuffer.toString();
        objArr[1] = str;
        File file2 = d1.f345482a;
        synchronized (d1.class) {
            String str2 = String.format("(%s), %s", objArr);
            if (str2 == null) {
                str2 = "";
            }
            String str3 = ((Object) DateFormat.format("[yyyy-MM-dd HH:mm:ss] ", new Date())) + str2;
            m2.s("MicroMsg.FileDisappearedObserver", str3, null);
            d1.f345482a.mkdirs();
            try {
                file = d1.f345483b;
            } catch (Throwable th6) {
                m2.n("MicroMsg.FileDisappearedObserver", th6, "", new Object[0]);
            }
            if (file.exists()) {
                w6.S(d1.f345483b.getAbsolutePath(), str3.getBytes(StandardCharsets.UTF_8));
            } else {
                file.createNewFile();
                w6.S(d1.f345483b.getAbsolutePath(), str3.getBytes(StandardCharsets.UTF_8));
            }
        }
        i1 i1Var = this.f345487a;
        if (i1Var != null) {
            h1 h1Var = (h1) i1Var;
            h1Var.getClass();
            if (str == null || !str.endsWith("EnMicroMsg.db")) {
                return;
            }
            h1Var.b(i16, 4, 10);
            h1Var.b(i16, 512, 11);
            h1Var.b(i16, 1024, 12);
            h1Var.b(i16, 2048, 15);
            h1Var.b(i16, 64, 13);
            h1Var.b(i16, 128, 14);
        }
    }
}
