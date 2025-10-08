package tv0;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicInteger;
import wq4.p06;

/* loaded from: classes4.dex */
public class w {

    /* renamed from: l */
    public static final /* synthetic */ int f367137l = 0;

    /* renamed from: c */
    public final int f367140c;

    /* renamed from: d */
    public long f367141d;

    /* renamed from: e */
    public int f367142e;

    /* renamed from: f */
    public int f367143f;

    /* renamed from: g */
    public final int f367144g;

    /* renamed from: a */
    public Object f367138a = null;

    /* renamed from: b */
    public int f367139b = 1;

    /* renamed from: h */
    public StringBuffer f367145h = new StringBuffer();

    /* renamed from: i */
    public StringBuffer f367146i = new StringBuffer();

    /* renamed from: j */
    public StringBuffer f367147j = new StringBuffer();

    /* renamed from: k */
    public StringBuffer f367148k = new StringBuffer();

    static {
        new AtomicInteger(0);
    }

    public w(int i16, int i17) {
        this.f367140c = 0;
        this.f367140c = i16;
        this.f367144g = i17;
    }

    public static w b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        p06 p06Var = new p06();
        try {
            p06Var.parseFrom(bArr);
            w wVar = new w(p06Var.f406941d, p06Var.f406942e);
            wVar.f367139b = p06Var.f406943f;
            wVar.f367141d = p06Var.f406944g;
            wVar.f367142e = p06Var.f406945h;
            wVar.f367143f = p06Var.f406946i;
            wVar.f367145h = new StringBuffer(p06Var.f406947m);
            wVar.f367148k = new StringBuffer(p06Var.f406948n);
            wVar.f367146i = new StringBuffer(p06Var.f406949o);
            wVar.f367147j = new StringBuffer(p06Var.f406950p);
            return wVar;
        } catch (Exception e16) {
            m2.e("MicroMsg.StatisticsOplog", "putIntent " + e16.getMessage(), null);
            return null;
        }
    }

    public static w c(int i16) {
        return new w(i16, 4);
    }

    public static w d(int i16) {
        return new w(i16, 1);
    }

    public static w f(Intent intent) {
        byte[] byteArrayExtra = intent.getByteArrayExtra("intent_key_StatisticsOplog");
        if (byteArrayExtra == null) {
            return null;
        }
        return b(byteArrayExtra);
    }

    public boolean a(int i16) {
        this.f367138a = Integer.valueOf(i16);
        return true;
    }

    public byte[] e() {
        p06 p06Var = new p06();
        p06Var.f406941d = this.f367140c;
        p06Var.f406942e = this.f367144g;
        p06Var.f406943f = this.f367139b;
        p06Var.f406944g = this.f367141d;
        p06Var.f406945h = this.f367142e;
        p06Var.f406946i = this.f367143f;
        p06Var.f406947m = this.f367145h.toString();
        p06Var.f406948n = this.f367148k.toString();
        p06Var.f406949o = this.f367146i.toString();
        p06Var.f406950p = this.f367147j.toString();
        try {
            return p06Var.toByteArray();
        } catch (Exception e16) {
            m2.e("MicroMsg.StatisticsOplog", "putIntent " + e16.getMessage(), null);
            return null;
        }
    }

    public void g(Intent intent) {
        byte[] bArrE = e();
        if (bArrE == null) {
            return;
        }
        intent.putExtra("intent_key_StatisticsOplog", bArrE);
    }
}
