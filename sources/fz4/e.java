package fz4;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.List;
import nt0.n8;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class e implements n {

    /* renamed from: a */
    public final String f234416a;

    /* renamed from: b */
    public final long f234417b;

    /* renamed from: c */
    public final long f234418c;

    /* renamed from: d */
    public Cursor f234419d;

    public e(String str, long j16, long j17) {
        this.f234416a = str;
        this.f234417b = j16;
        this.f234418c = j17;
    }

    @Override // fz4.n
    public int a() {
        return ((k8) n8.b().v()).V8(this.f234416a);
    }

    @Override // fz4.n
    public void b(hy4.n nVar) {
        long jE0 = ((b4) ((u1) ((i3) j1.s(i3.class))).ma()).e0(this.f234416a);
        Cursor cursorK3 = ((k8) n8.b().v()).k3(this.f234416a, Math.max(jE0, this.f234417b), this.f234418c);
        this.f234419d = cursorK3;
        cursorK3.moveToFirst();
        nVar.next();
    }

    @Override // fz4.n
    public void c(List list, m mVar) {
        try {
            this.f234419d.moveToFirst();
            while (!this.f234419d.isAfterLast()) {
                i8 i8Var = new i8();
                i8Var.convertFrom(this.f234419d);
                list.add(i8Var);
                this.f234419d.moveToNext();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ChattingLoader.ChattingSearchDataSource", e16, "", new Object[0]);
        }
        ((hy4.e) mVar).a();
    }

    @Override // fz4.n
    public void close() {
        this.f234419d.close();
    }

    @Override // fz4.n
    public long d() {
        return 0L;
    }
}
