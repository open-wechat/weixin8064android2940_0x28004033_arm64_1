package fz4;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import hz4.v;
import java.util.ArrayList;
import java.util.List;
import nt0.n8;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class l implements n {

    /* renamed from: a */
    public Cursor f234445a;

    /* renamed from: b */
    public final String f234446b;

    /* renamed from: c */
    public int f234447c;

    /* renamed from: d */
    public final int f234448d;

    /* renamed from: e */
    public final k f234449e;

    /* renamed from: f */
    public long f234450f;

    /* renamed from: g */
    public final List f234451g = new ArrayList();

    public l(String str, int i16, int i17, hy4.m mVar, k kVar) {
        this.f234446b = str;
        this.f234447c = i16;
        this.f234448d = i17;
        this.f234449e = kVar;
    }

    @Override // fz4.n
    public int a() {
        return this.f234448d;
    }

    @Override // fz4.n
    public void b(hy4.n nVar) {
        b4 b4Var = (b4) ((u1) ((i3) j1.s(i3.class))).ma();
        String str = this.f234446b;
        this.f234450f = b4Var.e0(str);
        int i16 = this.f234447c;
        k kVar = this.f234449e;
        if (i16 < ((v) kVar).a() * 3) {
            this.f234447c = ((v) kVar).a() * 3;
        }
        Cursor cursorG4 = ((k8) n8.b().v()).G4(str, this.f234447c, this.f234450f);
        this.f234445a = cursorG4;
        List list = this.f234451g;
        try {
            cursorG4.moveToFirst();
            i8 i8Var = null;
            while (!this.f234445a.isAfterLast()) {
                i8 i8Var2 = new i8();
                i8Var2.convertFrom(this.f234445a);
                ((ArrayList) list).add(i8Var2);
                this.f234445a.moveToNext();
                if (i8Var != null) {
                    ((v) kVar).b(i8Var, i8Var2);
                }
                i8Var = i8Var2;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ChattingLoader.ChattingServiceNotifyDataSource", e16, "", new Object[0]);
        }
        nVar.next();
    }

    @Override // fz4.n
    public void c(List list, m mVar) {
        list.addAll(this.f234451g);
        ((hy4.e) mVar).a();
    }

    @Override // fz4.n
    public void close() {
        this.f234445a.close();
    }

    @Override // fz4.n
    public long d() {
        return this.f234450f;
    }
}
