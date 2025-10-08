package s62;

import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import ld2.w1;
import md2.k4;
import wq4.pc1;
import wq4.qc1;
import wq4.sq1;
import wq4.th1;
import wq4.uq1;
import wq4.vq1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class n0 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352220c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352220c = "LiveKtvInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) throws Throwable {
        String username;
        uq1 uq1Var;
        String str;
        uq1 uq1Var2;
        String str2;
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.i0(msgList);
        if (xa1Var != null) {
            k4 k4Var = k4.f304092a;
            th1 th1Var = (th1) xa1Var.getCustom(13);
            String str3 = "";
            if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            if (k4Var.k2(username)) {
                return;
            }
            int integer = xa1Var.getInteger(1);
            tb2.e eVar = this.f342852a;
            if (integer != 20110) {
                if (integer != 20115) {
                    return;
                }
                pc1 pc1Var = new pc1();
                if (!(xa1Var.getByteString(4) != null)) {
                    xa1Var = null;
                }
                if (xa1Var != null) {
                    com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                    byte[] bArrG = byteString != null ? byteString.g() : null;
                    if (bArrG != null) {
                        try {
                            pc1Var.parseFrom(bArrG);
                        } catch (Exception e16) {
                            m2.m("safeParser", "", e16);
                        }
                    }
                }
                if (pc1Var.f407279e > 0) {
                    LinkedList linkedList = new LinkedList();
                    sq1 sq1Var = pc1Var.f407278d;
                    if (sq1Var != null) {
                        linkedList.add(sq1Var);
                        String str4 = w1.f297837a;
                        vq1 vq1Var = sq1Var.f410100o;
                        if (vq1Var != null) {
                            String unique_id = sq1Var.f410093e;
                            kotlin.jvm.internal.o.f(unique_id, "unique_id");
                            String song_mid = sq1Var.f410092d;
                            kotlin.jvm.internal.o.f(song_mid, "song_mid");
                            w1.e(vq1Var, unique_id, song_mid);
                        }
                    }
                    sq1 sq1Var2 = pc1Var.f407280f;
                    if (sq1Var2 != null) {
                        linkedList.add(sq1Var2);
                    }
                    ((ae2.g) eVar.a(ae2.g.class)).J3("curPlayMsg", linkedList, pc1Var.f407279e);
                    return;
                }
                return;
            }
            qc1 qc1Var = new qc1();
            xa1 xa1Var2 = xa1Var.getByteString(4) != null ? xa1Var : null;
            if (xa1Var2 != null) {
                com.tencent.mm.protobuf.g byteString2 = xa1Var2.getByteString(4);
                byte[] bArrG2 = byteString2 != null ? byteString2.g() : null;
                if (bArrG2 != null) {
                    try {
                        qc1Var.parseFrom(bArrG2);
                    } catch (Exception e17) {
                        m2.m("safeParser", "", e17);
                    }
                }
            }
            ((ae2.g) eVar.a(ae2.g.class)).L3("listChangeMsg", qc1Var.f408192g);
            int i16 = qc1Var.f408191f;
            LinkedList<sq1> song_info_list = qc1Var.f408190e;
            if (i16 > 0) {
                th1 th1Var2 = (th1) xa1Var.getCustom(13);
                sq1 sq1Var3 = qc1Var.f408194i;
                if (th1Var2 != null && sq1Var3 != null) {
                    int i17 = qc1Var.f408189d;
                    if (i17 == 2) {
                        FinderContact finderContact2 = (FinderContact) th1Var2.getCustom(0);
                        if (kotlin.jvm.internal.o.b(finderContact2 != null ? finderContact2.getUsername() : null, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n) && ((ae2.g) eVar.a(ae2.g.class)).G3(sq1Var3)) {
                            vq1 vq1Var2 = sq1Var3.f410100o;
                            if (vq1Var2 != null && (uq1Var = vq1Var2.f412736d) != null && (str = uq1Var.f411871e) != null) {
                                String str5 = "\u300a" + str + '\u300b';
                                if (str5 != null) {
                                    str3 = str5;
                                }
                            }
                            h(a3.f181960a.getResources().getString(R.string.miy) + str3);
                        }
                    } else if (i17 == 3) {
                        FinderContact finderContact3 = (FinderContact) th1Var2.getCustom(0);
                        if (kotlin.jvm.internal.o.b(finderContact3 != null ? finderContact3.getUsername() : null, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n) && ((ae2.g) eVar.a(ae2.g.class)).G3(sq1Var3)) {
                            vq1 vq1Var3 = sq1Var3.f410100o;
                            if (vq1Var3 != null && (uq1Var2 = vq1Var3.f412736d) != null && (str2 = uq1Var2.f411871e) != null) {
                                String str6 = "\u300a" + str2 + '\u300b';
                                if (str6 != null) {
                                    str3 = str6;
                                }
                            }
                            h(a3.f181960a.getResources().getString(R.string.f47480mj2) + str3);
                        }
                    } else if (i17 == 4) {
                        FinderContact finderContact4 = (FinderContact) th1Var2.getCustom(0);
                        if (kotlin.jvm.internal.o.b(finderContact4 != null ? finderContact4.getUsername() : null, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n)) {
                            if (((ae2.g) eVar.a(ae2.g.class)).G3(sq1Var3)) {
                                ((ae2.g) eVar.a(ae2.g.class)).B3(new ae2.a(false));
                            }
                            String string = a3.f181960a.getResources().getString(R.string.f47478mj0);
                            kotlin.jvm.internal.o.f(string, "getString(...)");
                            h(string);
                        }
                    } else if (i17 == 5) {
                        FinderContact finderContact5 = (FinderContact) th1Var2.getCustom(0);
                        if (kotlin.jvm.internal.o.b(finderContact5 != null ? finderContact5.getUsername() : null, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n)) {
                            if (((ae2.g) eVar.a(ae2.g.class)).G3(sq1Var3)) {
                                ((ae2.g) eVar.a(ae2.g.class)).B3(new ae2.a(true));
                            }
                            String string2 = a3.f181960a.getResources().getString(R.string.miz);
                            kotlin.jvm.internal.o.f(string2, "getString(...)");
                            h(string2);
                        }
                    } else if (i17 == 6) {
                        FinderContact finderContact6 = (FinderContact) th1Var2.getCustom(0);
                        if (kotlin.jvm.internal.o.b(finderContact6 != null ? finderContact6.getUsername() : null, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n)) {
                            String string3 = a3.f181960a.getResources().getString(R.string.f47479mj1);
                            kotlin.jvm.internal.o.f(string3, "getString(...)");
                            h(string3);
                        } else {
                            String string4 = a3.f181960a.getResources().getString(R.string.mjy);
                            kotlin.jvm.internal.o.f(string4, "getString(...)");
                            h(string4);
                        }
                    }
                }
                ae2.g gVar = (ae2.g) eVar.a(ae2.g.class);
                kotlin.jvm.internal.o.f(song_info_list, "song_info_list");
                gVar.J3("listChangeMsg", song_info_list, qc1Var.f408191f);
            }
            StringBuilder sb6 = new StringBuilder("KTV appmsg: mod_type ");
            sb6.append(qc1Var.f408189d);
            sb6.append(", song list ");
            kotlin.jvm.internal.o.f(song_info_list, "song_info_list");
            ArrayList arrayList = new ArrayList(ph5.d0.q(song_info_list, 10));
            for (sq1 sq1Var4 : song_info_list) {
                arrayList.add(sq1Var4.f410092d + ": " + sq1Var4.f410100o.f412736d.f411871e);
            }
            sb6.append(arrayList);
            m2.j(this.f352220c, sb6.toString(), null);
        }
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20110, 20115};
    }

    public final void h(String str) {
        ah0.v.V(new m0(str));
    }
}
