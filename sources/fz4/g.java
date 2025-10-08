package fz4;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import hz4.o;
import java.util.ArrayList;
import java.util.List;
import nt0.n8;
import r53.i3;
import rg0.j1;
import s53.e0;

/* loaded from: classes7.dex */
public class g implements n {

    /* renamed from: a */
    public Cursor f234420a;

    /* renamed from: b */
    public final String f234421b;

    /* renamed from: c */
    public final int f234422c;

    /* renamed from: d */
    public final int f234423d;

    /* renamed from: e */
    public final hy4.m f234424e;

    /* renamed from: f */
    public final f f234425f;

    /* renamed from: g */
    public long f234426g;

    public g(String str, int i16, int i17, hy4.m mVar, f fVar) {
        this.f234421b = str;
        this.f234422c = i16;
        this.f234423d = i17;
        this.f234424e = mVar;
        this.f234425f = fVar;
    }

    @Override // fz4.n
    public int a() {
        return this.f234423d;
    }

    @Override // fz4.n
    public void b(hy4.n nVar) {
        b4 b4Var = (b4) ((u1) ((i3) j1.s(i3.class))).ma();
        String str = this.f234421b;
        this.f234426g = b4Var.e0(str);
        e0 e0VarV = n8.b().v();
        this.f234420a = ((k8) e0VarV).G4(str, this.f234422c, this.f234426g);
        nVar.next();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0, types: [fz4.g] */
    @Override // fz4.n
    public void c(List list, m mVar) {
        ?? arrayList = new ArrayList();
        e(arrayList);
        hy4.m mVar2 = hy4.m.ACTION_POSITION;
        f fVar = this.f234425f;
        int i16 = this.f234422c;
        boolean zA = false;
        hy4.m mVar3 = this.f234424e;
        if (mVar3 != mVar2 && mVar3 != hy4.m.ACTION_UPDATE) {
            if (i16 < 2 || arrayList.size() < i16) {
                m2.s("MicroMsg.ChattingLoader.ChattingServiceNotifyDataSource", "check if need load more data, but list is null or less than expect, except count: %d, actual count: %d", Integer.valueOf(i16), Integer.valueOf(arrayList.size()));
            } else {
                zA = ((o) fVar).a((i8) arrayList.get(0), (i8) arrayList.get(1));
                m2.j("MicroMsg.ChattingLoader.ChattingServiceNotifyDataSource", "need load more data: %b", Boolean.valueOf(zA));
            }
        }
        if (zA) {
            m2.j("MicroMsg.ChattingLoader.ChattingServiceNotifyDataSource", "contain flex data, load more", null);
            arrayList.clear();
            close();
            b4 b4Var = (b4) ((u1) ((i3) j1.s(i3.class))).ma();
            String str = this.f234421b;
            this.f234420a = ((k8) n8.b().v()).G4(str, Math.min(i16 + 8, this.f234423d), b4Var.e0(str));
            e(arrayList);
            int i17 = 7;
            while (i17 > 0) {
                int i18 = i17 - 1;
                if (!((o) fVar).a((i8) arrayList.get(i17), (i8) arrayList.get(i18))) {
                    break;
                } else {
                    i17 = i18;
                }
            }
            arrayList = arrayList.subList(i17, arrayList.size());
        }
        list.addAll(arrayList);
        ((hy4.e) mVar).a();
    }

    @Override // fz4.n
    public void close() {
        this.f234420a.close();
    }

    @Override // fz4.n
    public long d() {
        return this.f234426g;
    }

    public final void e(List list) {
        try {
            this.f234420a.moveToFirst();
            while (!this.f234420a.isAfterLast()) {
                i8 i8Var = new i8();
                i8Var.convertFrom(this.f234420a);
                list.add(i8Var);
                this.f234420a.moveToNext();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ChattingLoader.ChattingServiceNotifyDataSource", e16, "", new Object[0]);
        }
    }
}
