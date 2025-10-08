package fz4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.List;
import nt0.n8;
import s53.e0;

/* loaded from: classes7.dex */
public class d implements n {

    /* renamed from: a */
    public Cursor f234409a;

    /* renamed from: b */
    public final String f234410b;

    /* renamed from: c */
    public final int f234411c;

    /* renamed from: d */
    public final int f234412d;

    /* renamed from: e */
    public final long f234413e;

    public d(String str, int i16, int i17, long j16) {
        this.f234410b = str;
        this.f234411c = i16;
        this.f234412d = i17;
        this.f234413e = j16;
    }

    @Override // fz4.n
    public int a() {
        return this.f234412d;
    }

    @Override // fz4.n
    public void b(hy4.n nVar) {
        e0 e0VarV = n8.b().v();
        this.f234409a = ((k8) e0VarV).G4(this.f234410b, this.f234411c, this.f234413e);
        nVar.next();
    }

    @Override // fz4.n
    public void c(final List list, m mVar) {
        qy4.k.a("fillItem", new di5.a() { // from class: fz4.d$$a
            @Override // di5.a
            public final Object invoke() {
                List list2 = list;
                d dVar = this.f234414d;
                dVar.getClass();
                System.currentTimeMillis();
                try {
                    dVar.f234409a.moveToFirst();
                    while (!dVar.f234409a.isAfterLast()) {
                        i8 i8Var = new i8();
                        i8Var.convertFrom(dVar.f234409a);
                        list2.add(i8Var);
                        dVar.f234409a.moveToNext();
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.ChattingLoader.ChattingNormalDataSource", e16, "", new Object[0]);
                }
                if (!m2.k()) {
                    return null;
                }
                list2.size();
                System.currentTimeMillis();
                return null;
            }
        });
        ((hy4.e) mVar).a();
    }

    @Override // fz4.n
    public void close() {
        this.f234409a.close();
    }

    @Override // fz4.n
    public long d() {
        return this.f234413e;
    }
}
