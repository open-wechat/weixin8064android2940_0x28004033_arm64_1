package nw0;

import com.tencent.mm.msgsubscription.ShowInfo;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.WordingInfo;
import com.tencent.mm.protobuf.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.l;
import wq4.nu3;
import wq4.o46;
import wq4.q46;
import wq4.r46;
import wq4.t46;
import wq4.yf5;

/* loaded from: classes13.dex */
public final class f extends ww0.e implements ww0.b {

    /* renamed from: a */
    public String f314848a;

    /* renamed from: b */
    public String f314849b;

    /* renamed from: c */
    public final int f314850c;

    /* renamed from: d */
    public final List f314851d;

    /* renamed from: e */
    public ww0.d f314852e;

    /* renamed from: f */
    public e f314853f;

    /* renamed from: g */
    public final boolean f314854g;

    /* renamed from: h */
    public String f314855h;

    /* renamed from: i */
    public SubscribeMsgRequestDialogUiData f314856i;

    /* renamed from: j */
    public int f314857j;

    /* renamed from: k */
    public String f314858k;

    /* renamed from: l */
    public String f314859l;

    /* renamed from: m */
    public byte[] f314860m;

    public f(String username, String appId, int i16) {
        o.g(username, "username");
        o.g(appId, "appId");
        this.f314848a = username;
        this.f314849b = appId;
        this.f314850c = i16;
        this.f314851d = new ArrayList();
        this.f314855h = "";
        this.f314858k = "";
        this.f314859l = "";
        this.f314860m = new byte[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(ww0.a r8) {
        /*
            r7 = this;
            java.lang.String r0 = "dispatcher"
            kotlin.jvm.internal.o.g(r8, r0)
            int r0 = ww0.d.f417746a
            wq4.p46 r0 = new wq4.p46
            r0.<init>()
            wq4.q46 r1 = new wq4.q46
            r1.<init>()
            ww0.c r2 = new ww0.c
            r3 = 2920(0xb68, float:4.092E-42)
            java.lang.String r4 = "/cgi-bin/mmbiz-bin/bizattr/subscribemsg"
            r2.<init>(r0, r1, r3, r4)
            r7.f314852e = r2
            java.lang.String r0 = "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.SubscribeMsgReq"
            wq4.df5 r1 = r2.f417742b
            kotlin.jvm.internal.o.e(r1, r0)
            wq4.p46 r1 = (wq4.p46) r1
            int r0 = r7.f314857j
            r1.f407081q = r0
            java.lang.String r0 = r7.f314858k
            r1.f407082r = r0
            java.lang.String r0 = r7.f314859l
            r1.f407083s = r0
            java.util.List r0 = r7.f314851d
            r2 = 6
            int r3 = r7.f314850c
            r4 = 1
            java.util.LinkedList r5 = r1.f407073f
            if (r3 == r4) goto L66
            r6 = 2
            if (r3 == r6) goto L48
            r6 = 3
            if (r3 == r6) goto L48
            r6 = 5
            if (r3 == r6) goto L48
            if (r3 == r2) goto L66
            goto Lc6
        L48:
            java.lang.String r2 = r7.f314848a
            r1.f407071d = r2
            java.lang.String r2 = r7.f314849b
            r1.f407074g = r2
            r1.f407072e = r3
            r5.addAll(r0)
            java.lang.String r0 = r7.f314855h
            int r0 = r0.length()
            if (r0 <= 0) goto L5e
            goto L5f
        L5e:
            r4 = 0
        L5f:
            if (r4 == 0) goto Lc6
            java.lang.String r0 = r7.f314855h
            r1.f407077m = r0
            goto Lc6
        L66:
            java.lang.String r6 = r7.f314848a
            r1.f407071d = r6
            java.lang.String r6 = r7.f314849b
            r1.f407074g = r6
            r1.f407072e = r3
            r1.f407075h = r4
            boolean r4 = r7.f314854g
            r1.f407076i = r4
            r5.addAll(r0)
            if (r3 != r2) goto Lc6
            com.tencent.mm.protobuf.g r0 = new com.tencent.mm.protobuf.g
            byte[] r2 = r7.f314860m
            r0.<init>(r2)
            r1.f407078n = r0
            wq4.my4 r0 = new wq4.my4
            r0.<init>()
            r1.f407079o = r0
            com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData r2 = r7.f314856i
            if (r2 == 0) goto Lc6
            int r3 = r2.f67655e
            r0.f405257e = r3
            int r3 = r2.f67654d
            r0.f405256d = r3
            java.util.ArrayList r0 = r2.f67656f
            java.util.Iterator r0 = r0.iterator()
        L9d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lc6
            java.lang.Object r2 = r0.next()
            com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData$ItemUiData r2 = (com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData.ItemUiData) r2
            wq4.my4 r3 = r1.f407079o
            java.util.LinkedList r3 = r3.f405258f
            wq4.s46 r4 = new wq4.s46
            r4.<init>()
            java.lang.String r5 = r2.f67657d
            r4.f409604d = r5
            int r5 = r2.f67658e
            r4.f409605e = r5
            boolean r5 = r2.f67659f
            r4.f409606f = r5
            boolean r2 = r2.f67660g
            r4.f409607g = r2
            r3.add(r4)
            goto L9d
        Lc6:
            ww0.d r0 = r7.f314852e
            kotlin.jvm.internal.o.d(r0)
            int r8 = r8.a(r0, r7, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: nw0.f.a(ww0.a):int");
    }

    public void b(int i16, int i17, String str, ww0.e eVar) {
        int i18;
        String str2;
        f fVar;
        String str3 = "";
        if (i16 != 0) {
            i18 = i16;
            str2 = "";
            fVar = this;
        } else {
            if (i17 == 0) {
                ww0.d dVar = this.f314852e;
                o.d(dVar);
                yf5 yf5Var = ((ww0.c) dVar).f417743c;
                o.e(yf5Var, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.SubscribeMsgResp");
                q46 q46Var = (q46) yf5Var;
                e eVar2 = this.f314853f;
                if (eVar2 != null) {
                    String str4 = str == null ? "" : str;
                    ArrayList arrayList = new ArrayList();
                    LinkedList InfoList = q46Var.f408018d;
                    o.f(InfoList, "InfoList");
                    Iterator it = InfoList.iterator();
                    while (it.hasNext()) {
                        o46 o46Var = (o46) it.next();
                        ArrayList arrayList2 = new ArrayList();
                        LinkedList<nu3> KeyWordList = o46Var.f406279h;
                        o.f(KeyWordList, "KeyWordList");
                        for (nu3 nu3Var : KeyWordList) {
                            arrayList2.add(new l(nu3Var.f406022d, nu3Var.f406023e));
                        }
                        String str5 = o46Var.f406278g;
                        String str6 = str5 == null ? str3 : str5;
                        String str7 = o46Var.f406275d;
                        String str8 = str7 == null ? str3 : str7;
                        int i19 = o46Var.f406276e;
                        int i26 = o46Var.f406277f;
                        String str9 = str3;
                        int i27 = o46Var.f406280i;
                        Iterator it5 = it;
                        boolean z16 = o46Var.f406282n == 1;
                        String str10 = o46Var.f406284p;
                        String str11 = str10 == null ? str9 : str10;
                        String str12 = o46Var.f406285q;
                        String str13 = str12 == null ? str9 : str12;
                        boolean z17 = o46Var.f406283o == 1;
                        int i28 = o46Var.f406286r;
                        boolean z18 = o46Var.f406288t == 1;
                        boolean z19 = o46Var.f406287s == 1;
                        String str14 = o46Var.f406289u;
                        arrayList.add(new SubscribeMsgTmpItem(str6, str8, i19, i26, arrayList2, i27, z16, str11, str13, z17, i28, z19, z18, str14 == null ? str9 : str14, o46Var.f406290v == 1, o46Var.f406291w == 1, o46Var.f406293y, o46Var.f406294z));
                        str3 = str9;
                        it = it5;
                    }
                    String str15 = str3;
                    boolean z26 = q46Var.f408023i == 1;
                    String str16 = q46Var.f408021g;
                    String str17 = str16 == null ? str15 : str16;
                    String str18 = q46Var.f408020f;
                    if (str18 == null) {
                        str18 = str15;
                    }
                    int i29 = q46Var.f408024m;
                    boolean z27 = q46Var.f408022h == 1;
                    boolean z28 = q46Var.f408035x == 1;
                    t46 t46Var = q46Var.f408019e;
                    String str19 = t46Var != null ? t46Var.f410485d : null;
                    String str20 = str19 == null ? str15 : str19;
                    String str21 = t46Var != null ? t46Var.f410486e : null;
                    String str22 = str21 == null ? str15 : str21;
                    String str23 = t46Var != null ? t46Var.f410487f : null;
                    String str24 = str23 == null ? str15 : str23;
                    String str25 = t46Var != null ? t46Var.f410488g : null;
                    String str26 = str25 == null ? str15 : str25;
                    String str27 = t46Var != null ? t46Var.f410489h : null;
                    String str28 = str27 == null ? str15 : str27;
                    String str29 = t46Var != null ? t46Var.f410490i : null;
                    String str30 = str29 == null ? str15 : str29;
                    String str31 = t46Var != null ? t46Var.f410491m : null;
                    String str32 = str31 == null ? str15 : str31;
                    String str33 = t46Var != null ? t46Var.f410492n : null;
                    String str34 = str33 == null ? str15 : str33;
                    String str35 = t46Var != null ? t46Var.f410493o : null;
                    String str36 = str35 == null ? str15 : str35;
                    String str37 = t46Var != null ? t46Var.f410494p : null;
                    String str38 = str37 == null ? str15 : str37;
                    String str39 = t46Var != null ? t46Var.f410495q : null;
                    WordingInfo wordingInfo = new WordingInfo(str20, str22, str24, str26, str28, str30, str32, str34, str36, str38, str39 == null ? str15 : str39);
                    boolean z29 = q46Var.f408025n == 1;
                    boolean z36 = q46Var.f408026o == 1;
                    boolean z37 = q46Var.f408037z == 1;
                    g gVar = q46Var.f408027p;
                    byte[] bArrG = gVar != null ? gVar.g() : null;
                    if (bArrG == null) {
                        bArrG = new byte[0];
                    }
                    byte[] bArr = bArrG;
                    int i36 = q46Var.f408033v;
                    r46 r46Var = q46Var.f408034w;
                    int i37 = r46Var != null ? r46Var.f408741d : -1;
                    String str40 = r46Var != null ? r46Var.f408742e : null;
                    if (str40 == null) {
                        str40 = str15;
                    }
                    String str41 = r46Var != null ? r46Var.f408743f : null;
                    if (str41 == null) {
                        str41 = str15;
                    }
                    ShowInfo showInfo = new ShowInfo(i37, str40, str41);
                    String str42 = q46Var.f408031t;
                    String str43 = str42 == null ? str15 : str42;
                    String str44 = q46Var.f408032u;
                    String str45 = str44 == null ? str15 : str44;
                    int i38 = q46Var.f408028q;
                    String str46 = q46Var.f408029r;
                    String str47 = str46 == null ? str15 : str46;
                    boolean z38 = q46Var.f408030s;
                    String str48 = q46Var.f408036y;
                    if (str48 != null) {
                        str15 = str48;
                    }
                    eVar2.a(i16, i17, str4, new SubscribeMsgRequestResult(z26, str17, str18, i29, arrayList, z27, z28, wordingInfo, z29, z36, z37, bArr, i36, showInfo, str43, str45, i38, str47, z38, str15));
                    return;
                }
                return;
            }
            str2 = "";
            fVar = this;
            i18 = i16;
        }
        e eVar3 = fVar.f314853f;
        if (eVar3 != null) {
            eVar3.a(i18, i17, str == null ? str2 : str, null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(String username, int i16) {
        this(username, "", i16);
        o.g(username, "username");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(String username, int i16, boolean z16) {
        this(username, i16);
        o.g(username, "username");
        this.f314854g = z16;
    }
}
