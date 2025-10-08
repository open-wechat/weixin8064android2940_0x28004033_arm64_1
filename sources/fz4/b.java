package fz4;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.v;
import java.util.Collections;
import java.util.List;
import nt0.n8;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class b implements n {

    /* renamed from: a, reason: collision with root package name */
    public Cursor f234402a;

    /* renamed from: b, reason: collision with root package name */
    public final String f234403b;

    /* renamed from: c, reason: collision with root package name */
    public final long f234404c;

    /* renamed from: d, reason: collision with root package name */
    public final int f234405d;

    /* renamed from: e, reason: collision with root package name */
    public final int f234406e;

    public b(String str, long j16, int i16, int i17) {
        this.f234403b = str;
        this.f234404c = j16;
        this.f234406e = i17;
        this.f234405d = i16;
    }

    @Override // fz4.n
    public int a() {
        return this.f234406e;
    }

    @Override // fz4.n
    public void b(hy4.n nVar) {
        b4 b4Var = (b4) ((u1) ((i3) j1.s(i3.class))).ma();
        String str = this.f234403b;
        long jE0 = b4Var.e0(str);
        long j16 = this.f234404c;
        Long lValueOf = Long.valueOf(j16);
        int i16 = this.f234405d;
        m2.j("MicroMsg.ChattingLoader.ChattingBizDataSource", "[ChattingBizDataSource] talker:%s bizChatId:%s,count:%s totalCount:%s createTime:%s", str, lValueOf, Integer.valueOf(i16), Integer.valueOf(this.f234406e), Long.valueOf(jE0));
        v vVarK = n8.b().k();
        String str2 = "SELECT * FROM " + vVarK.e(str) + " WHERE " + vVarK.n(str, j16) + " ORDER BY createTime DESC LIMIT " + i16;
        m2.j("MicroMsg.BizChatMessageStorage", "getBizInitCursor talker:%s, bizChatId:%s, limitCount:%s, sql:[%s]", str, Long.valueOf(j16), Integer.valueOf(i16), str2);
        Cursor cursorA = vVarK.d().a(str2, null, 0);
        this.f234402a = cursorA;
        cursorA.moveToFirst();
        nVar.next();
    }

    @Override // fz4.n
    public void c(List list, m mVar) {
        this.f234402a.moveToFirst();
        while (!this.f234402a.isAfterLast()) {
            i8 i8Var = new i8();
            i8Var.convertFrom(this.f234402a);
            list.add(i8Var);
            m2.j("MicroMsg.ChattingLoader.ChattingBizDataSource", "ChattingBizDataSource fillItem: %s %s %s %s", i8Var.V0(), i8Var.G, Integer.valueOf(i8Var.J0()), Integer.valueOf(i8Var.getType()));
            this.f234402a.moveToNext();
        }
        Collections.sort(list, new a(this));
        ((hy4.e) mVar).a();
    }

    @Override // fz4.n
    public void close() {
        this.f234402a.close();
    }

    @Override // fz4.n
    public long d() {
        return 0L;
    }
}
