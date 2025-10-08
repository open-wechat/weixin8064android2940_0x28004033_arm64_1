package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.autogen.events.UpdateForwardMsgIdEvent;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.x8;
import dl.mt;
import dl.uz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import wq4.c07;
import wq4.d07;
import wq4.jw;
import wq4.o94;
import wq4.s07;

/* loaded from: classes7.dex */
public class SendAppMessageTask extends MainProcessTask {
    public static final Parcelable.Creator<SendAppMessageTask> CREATOR = new r1();
    public String A;
    public int A1;
    public ArrayList B1;
    public Runnable C1;
    public String D;
    public int D1;
    public String E;
    public int E1;
    public int F;
    public boolean F1;
    public String G1;
    public String H;
    public boolean H1;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public int f78157J;
    public int J1;
    public int K1;
    public String L;
    public boolean L1;
    public String M;
    public String M1;
    public String N;
    public String N1;
    public int O1;
    public String P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public String V;
    public String W;
    public String X;
    public int Y;
    public int Z;

    /* renamed from: f, reason: collision with root package name */
    public String f78158f;

    /* renamed from: g, reason: collision with root package name */
    public String f78159g;

    /* renamed from: h, reason: collision with root package name */
    public String f78160h;

    /* renamed from: i, reason: collision with root package name */
    public String f78161i;

    /* renamed from: l1, reason: collision with root package name */
    public String f78162l1;

    /* renamed from: m, reason: collision with root package name */
    public String f78163m;

    /* renamed from: n, reason: collision with root package name */
    public String f78164n;

    /* renamed from: o, reason: collision with root package name */
    public String f78165o;

    /* renamed from: p, reason: collision with root package name */
    public String f78166p;

    /* renamed from: p0, reason: collision with root package name */
    public String f78167p0;

    /* renamed from: p1, reason: collision with root package name */
    public String f78168p1;

    /* renamed from: q, reason: collision with root package name */
    public String f78169q;

    /* renamed from: q1, reason: collision with root package name */
    public String f78170q1;

    /* renamed from: r, reason: collision with root package name */
    public String f78171r;

    /* renamed from: r1, reason: collision with root package name */
    public String f78172r1;

    /* renamed from: s, reason: collision with root package name */
    public boolean f78173s;

    /* renamed from: s1, reason: collision with root package name */
    public String f78174s1;

    /* renamed from: t, reason: collision with root package name */
    public String f78175t;

    /* renamed from: t1, reason: collision with root package name */
    public String f78176t1;

    /* renamed from: u, reason: collision with root package name */
    public int f78177u;

    /* renamed from: u1, reason: collision with root package name */
    public String f78178u1;

    /* renamed from: v, reason: collision with root package name */
    public String f78179v;

    /* renamed from: v1, reason: collision with root package name */
    public String f78180v1;

    /* renamed from: w, reason: collision with root package name */
    public int f78181w;

    /* renamed from: w1, reason: collision with root package name */
    public String f78182w1;

    /* renamed from: x, reason: collision with root package name */
    public int f78183x;

    /* renamed from: x0, reason: collision with root package name */
    public String f78184x0;

    /* renamed from: x1, reason: collision with root package name */
    public String f78185x1;

    /* renamed from: y, reason: collision with root package name */
    public String f78186y;

    /* renamed from: y0, reason: collision with root package name */
    public String f78187y0;

    /* renamed from: y1, reason: collision with root package name */
    public int f78188y1;

    /* renamed from: z, reason: collision with root package name */
    public String f78189z;

    /* renamed from: z1, reason: collision with root package name */
    public String f78190z1;
    public int B = 1;
    public int C = 2;
    public int G = 0;
    public int K = 1000;
    public boolean I1 = false;

    public SendAppMessageTask() {
    }

    public static void x(SendAppMessageTask sendAppMessageTask, rn0.q qVar, String str, String str2) {
        sendAppMessageTask.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendAppMessageTask", "checkAddSignature thumbDataHash:%s, platformSignature:%s", str, str2);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        rn0.l lVar = new rn0.l();
        lVar.f347353d = str2;
        lVar.f347351b = str;
        qVar.f(lVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f78158f = parcel.readString();
        this.f78159g = parcel.readString();
        this.f78160h = parcel.readString();
        this.f78161i = parcel.readString();
        this.f78163m = parcel.readString();
        this.f78164n = parcel.readString();
        this.f78165o = parcel.readString();
        this.f78175t = parcel.readString();
        this.f78183x = parcel.readInt();
        this.f78166p = parcel.readString();
        this.f78169q = parcel.readString();
        this.f78171r = parcel.readString();
        this.f78173s = parcel.readInt() == 1;
        this.f78177u = parcel.readInt();
        this.f78179v = parcel.readString();
        this.f78181w = parcel.readInt();
        this.f78186y = parcel.readString();
        this.f78157J = parcel.readInt();
        this.K = parcel.readInt();
        this.L = parcel.readString();
        this.M = parcel.readString();
        this.N = parcel.readString();
        this.P = parcel.readString();
        this.Q = parcel.readByte() == 1;
        this.R = parcel.readInt() == 1;
        this.S = parcel.readInt() == 1;
        this.V = parcel.readString();
        this.T = parcel.readInt() == 1;
        this.W = parcel.readString();
        this.Y = parcel.readInt();
        this.X = parcel.readString();
        this.B1 = parcel.readArrayList(SendAppMessageTask.class.getClassLoader());
        this.f78189z = parcel.readString();
        this.Z = parcel.readInt();
        this.C = parcel.readInt();
        this.A = parcel.readString();
        this.F = parcel.readInt();
        this.B = parcel.readInt();
        this.f78167p0 = parcel.readString();
        this.f78184x0 = parcel.readString();
        this.f78187y0 = parcel.readString();
        this.f78162l1 = parcel.readString();
        this.U = parcel.readInt() == 1;
        this.f78168p1 = parcel.readString();
        this.f78170q1 = parcel.readString();
        this.f78172r1 = parcel.readString();
        this.f78174s1 = parcel.readString();
        this.f78176t1 = parcel.readString();
        this.f78178u1 = parcel.readString();
        this.f78180v1 = parcel.readString();
        this.f78182w1 = parcel.readString();
        this.f78185x1 = parcel.readString();
        this.f78188y1 = parcel.readInt();
        this.f78190z1 = parcel.readString();
        this.A1 = parcel.readInt();
        this.D1 = parcel.readInt();
        this.H1 = parcel.readInt() == 1;
        this.G1 = parcel.readString();
        this.I1 = parcel.readInt() == 1;
        this.G = parcel.readInt();
        this.D = parcel.readString();
        this.E = parcel.readString();
        this.J1 = parcel.readInt();
        this.K1 = parcel.readInt();
        this.H = parcel.readString();
        this.I = parcel.readString();
        this.F1 = parcel.readInt() == 1;
        this.L1 = parcel.readInt() == 1;
        this.N1 = parcel.readString();
        this.O1 = parcel.readInt();
        this.M1 = parcel.readString();
        this.E1 = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        Runnable runnable = this.C1;
        if (runnable != null) {
            ((n) runnable).run();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0377 A[LOOP:0: B:71:0x0371->B:73:0x0377, LOOP_END] */
    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void w() {
        /*
            Method dump skipped, instructions count: 981
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.share.SendAppMessageTask.w():void");
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeString(this.f78158f);
        parcel.writeString(this.f78159g);
        parcel.writeString(this.f78160h);
        parcel.writeString(this.f78161i);
        parcel.writeString(this.f78163m);
        parcel.writeString(this.f78164n);
        parcel.writeString(this.f78165o);
        parcel.writeString(this.f78175t);
        parcel.writeInt(this.f78183x);
        parcel.writeString(this.f78166p);
        parcel.writeString(this.f78169q);
        parcel.writeString(this.f78171r);
        parcel.writeInt(this.f78173s ? 1 : 0);
        parcel.writeInt(this.f78177u);
        parcel.writeString(this.f78179v);
        parcel.writeInt(this.f78181w);
        parcel.writeString(this.f78186y);
        parcel.writeInt(this.f78157J);
        parcel.writeInt(this.K);
        parcel.writeString(this.L);
        parcel.writeString(this.M);
        parcel.writeString(this.N);
        parcel.writeString(this.P);
        parcel.writeByte(this.Q ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.R ? 1 : 0);
        parcel.writeInt(this.S ? 1 : 0);
        parcel.writeString(this.V);
        parcel.writeInt(this.T ? 1 : 0);
        parcel.writeString(this.W);
        parcel.writeInt(this.Y);
        parcel.writeString(this.X);
        parcel.writeList(this.B1);
        parcel.writeString(this.f78189z);
        parcel.writeInt(this.Z);
        parcel.writeInt(this.C);
        parcel.writeString(this.A);
        parcel.writeInt(this.F);
        parcel.writeInt(this.B);
        parcel.writeString(this.f78167p0);
        parcel.writeString(this.f78184x0);
        parcel.writeString(this.f78187y0);
        parcel.writeString(this.f78162l1);
        parcel.writeInt(this.U ? 1 : 0);
        parcel.writeString(this.f78168p1);
        parcel.writeString(this.f78170q1);
        parcel.writeString(this.f78172r1);
        parcel.writeString(this.f78174s1);
        parcel.writeString(this.f78176t1);
        parcel.writeString(this.f78178u1);
        parcel.writeString(this.f78180v1);
        parcel.writeString(this.f78182w1);
        parcel.writeString(this.f78185x1);
        parcel.writeInt(this.f78188y1);
        parcel.writeString(this.f78190z1);
        parcel.writeInt(this.A1);
        parcel.writeInt(this.D1);
        parcel.writeInt(this.H1 ? 1 : 0);
        parcel.writeString(this.G1);
        parcel.writeInt(this.I1 ? 1 : 0);
        parcel.writeInt(this.G);
        parcel.writeString(this.D);
        parcel.writeString(this.E);
        parcel.writeInt(this.J1);
        parcel.writeInt(this.K1);
        parcel.writeString(this.H);
        parcel.writeString(this.I);
        parcel.writeInt(this.F1 ? 1 : 0);
        parcel.writeInt(this.L1 ? 1 : 0);
        parcel.writeString(this.N1);
        parcel.writeInt(this.O1);
        parcel.writeString(this.M1);
        parcel.writeInt(this.E1);
    }

    public final void y(rn0.q qVar, byte[] bArr, String str, StringBuilder sb6, int i16) {
        int size;
        rn0.e1 e1VarA = rn0.d1.a();
        String str2 = this.f78158f;
        String str3 = this.f78160h;
        ((ww.w0) e1VarA).getClass();
        Pair pairI = com.tencent.mm.pluginsdk.model.app.t0.I(qVar, str2, str3, str, null, bArr);
        if (pairI.second != null) {
            UpdateForwardMsgIdEvent updateForwardMsgIdEvent = new UpdateForwardMsgIdEvent();
            long jLongValue = ((Long) pairI.second).longValue();
            uz uzVar = updateForwardMsgIdEvent.f52257g;
            uzVar.f214304a = jLongValue;
            uzVar.f214305b = 0;
            uzVar.f214306c = str;
            updateForwardMsgIdEvent.e();
        }
        if (!x8.K0(this.f78163m)) {
            vr.r1 r1Var = (vr.r1) bv4.n0.c(vr.r1.class);
            String str4 = this.f78163m;
            ((a15.a) r1Var).getClass();
            HashMap mapA = com.tencent.mm.ui.k1.a(str4);
            if (!com.tencent.mm.storage.d3.E4(str) || mapA == null) {
                SendMsgEvent sendMsgEvent = new SendMsgEvent();
                mt mtVar = sendMsgEvent.f52094g;
                mtVar.f213611a = str;
                mtVar.f213612b = this.f78163m;
                mtVar.f213613c = nt0.b2.A(str);
                mtVar.f213614d = 0;
                sendMsgEvent.e();
            } else if (dv0.v1.a(str)) {
                dv0.t1 t1VarA = dv0.u1.a(str);
                t1VarA.e(this.f78163m);
                t1VarA.i(nt0.b2.A(str));
                t1VarA.f216435f = 1;
                t1VarA.f216437h = mapA;
                t1VarA.b();
            } else {
                dv0.t1 t1VarA2 = dv0.u1.a(str);
                t1VarA2.h(str);
                t1VarA2.e(this.f78163m);
                t1VarA2.i(nt0.b2.A(str));
                t1VarA2.f216435f = 1;
                t1VarA2.f216437h = mapA;
                t1VarA2.f216438i = 5;
                t1VarA2.a().a();
            }
        }
        if (str.toLowerCase().endsWith("@chatroom")) {
            List listD1 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().d1(str);
            size = listD1 != null ? ((LinkedList) listD1).size() : 0;
        } else {
            size = 1;
        }
        j2.d(this.f78158f, i16, this.L, this.M, str, this.f78160h, this.f78175t, this.N, this.P, size, sb6.toString(), this.X, this.Y, this.f78166p, this.Z, com.tencent.mm.storage.d3.E4(str) ? 2 : 1, this.f78189z);
    }

    public final void z(rn0.q qVar, byte[] bArr, StringBuilder sb6, int i16, boolean z16, boolean z17, String str, String str2, s07 s07Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1118;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/getshareinfo";
        c07 c07Var = new c07();
        c07Var.f396046d = this.f78158f;
        LinkedList linkedList = new LinkedList(x8.P1(this.f78164n.split(",")));
        c07Var.f396047e = linkedList;
        c07Var.f396049g = str;
        boolean z18 = this.L1;
        if (z18) {
            c07Var.f396048f = false;
        } else {
            c07Var.f396048f = z16;
        }
        c07Var.f396050h = this.H1;
        c07Var.f396051i = this.G1;
        c07Var.f396052m = z17;
        c07Var.f396053n = z17 ? 3 : 0;
        c07Var.f396054o = s07Var;
        c07Var.f396055p = z18;
        if (z18) {
            jw jwVar = new jw();
            if (vt0.d.a(this.f78164n) <= 2) {
                jwVar.f402712d = 2;
            } else {
                jwVar.f402712d = 1;
            }
            jwVar.f402713e = this.O1;
            jwVar.f402714f = new LinkedList();
            try {
                lf0.e eVar = new lf0.e(this.N1);
                for (int i17 = 0; i17 < eVar.length(); i17++) {
                    String string = eVar.getString(i17);
                    if (!x8.K0(string)) {
                        o94 o94Var = new o94();
                        o94Var.f406387e = string;
                        jwVar.f402714f.add(o94Var);
                    }
                }
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendAppMessageTask", "parse participant json:%s fail", this.N1);
            }
            jwVar.f402715g = this.f78160h;
            jwVar.f402716h = this.f78159g;
            jwVar.f402717i = this.f78175t;
            c07Var.f396056q = jwVar;
        }
        lVar.f66574a = c07Var;
        lVar.f66575b = new d07();
        com.tencent.mm.modelbase.c3.d(lVar.a(), new q1(this, linkedList, qVar, i16, str2, bArr, sb6), false);
    }

    public SendAppMessageTask(Parcel parcel) {
        q(parcel);
    }
}
