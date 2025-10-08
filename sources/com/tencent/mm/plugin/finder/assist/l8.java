package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.LinkedList;
import nt0.kc;
import wq4.at2;
import wq4.kd;
import wq4.mj6;
import wq4.nj6;
import wq4.oh5;
import wq4.q94;
import wq4.rg2;
import wq4.s11;
import wq4.yp3;
import wq4.ys2;

/* loaded from: classes7.dex */
public final class l8 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ String f96878a;

    /* renamed from: b */
    public final /* synthetic */ pp2.m4 f96879b;

    /* renamed from: c */
    public final /* synthetic */ pp2.m4 f96880c;

    public l8(String str, pp2.m4 m4Var, pp2.m4 m4Var2) {
        this.f96878a = str;
        this.f96879b = m4Var;
        this.f96880c = m4Var2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        int i16;
        int i17;
        LinkedList list;
        LinkedList list2;
        kd kdVar;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i18 = fVar.f66520a;
        String str = this.f96878a;
        if ((i18 == 0 && fVar.f66521b == 0) || (i16 = fVar.f66521b) == -5700 || i16 == -5701) {
            mj6 mj6Var = new mj6();
            mj6Var.set(0, (FinderContact) ((at2) fVar.f66523d).getCustom(1));
            mj6Var.set(1, Integer.valueOf(((at2) fVar.f66523d).getInteger(2)));
            mj6Var.set(2, ((at2) fVar.f66523d).getList(3));
            mj6Var.set(3, Integer.valueOf(((at2) fVar.f66523d).getInteger(5)));
            mj6Var.set(4, (s11) ((at2) fVar.f66523d).getCustom(6));
            if (((Number) ((o32.g) ((oh5.n) a20.f119218s9).getValue()).p()).intValue() == 1) {
                ys2 ys2Var = new ys2();
                ys2Var.set(2, 1);
                ys2Var.set(1, 1);
                LinkedList linkedList = new LinkedList();
                yp3 yp3Var = new yp3();
                yp3Var.set(3, "https://dldir1v6.qq.com/weixin/checkresupdate/icons_filled_music_dbffd75457b5423684dbbd330c2e3117.png");
                yp3Var.set(2, "\u8d85\u8fc7\u4e00\u5e74\u534a");
                yp3Var.set(1, "\u5173\u6ce8\u6211");
                linkedList.add(yp3Var);
                yp3 yp3Var2 = new yp3();
                yp3Var2.set(3, "https://dldir1v6.qq.com/weixin/checkresupdate/icons_filled_music_dbffd75457b5423684dbbd330c2e3117.png");
                yp3Var2.set(2, "\u7d2f\u8ba1\u56db\u4e2a\u6708");
                yp3Var2.set(1, "\u6210\u4e3a\u4f1a\u5458");
                linkedList.add(yp3Var2);
                yp3 yp3Var3 = new yp3();
                yp3Var3.set(3, "https://dldir1v6.qq.com/weixin/checkresupdate/icons_filled_music_dbffd75457b5423684dbbd330c2e3117.png");
                yp3Var3.set(2, "48");
                yp3Var3.set(1, "\u8bc4\u8bba\u6211");
                linkedList.add(yp3Var3);
                yp3 yp3Var4 = new yp3();
                yp3Var4.set(3, "https://dldir1v6.qq.com/weixin/checkresupdate/icons_filled_music_dbffd75457b5423684dbbd330c2e3117.png");
                yp3Var4.set(2, "48");
                yp3Var4.set(1, "\u8bc4\u8bba\u6211");
                linkedList.add(yp3Var4);
                yp3 yp3Var5 = new yp3();
                yp3Var5.set(3, "https://dldir1v6.qq.com/weixin/checkresupdate/icons_filled_music_dbffd75457b5423684dbbd330c2e3117.png");
                yp3Var5.set(2, "168");
                yp3Var5.set(1, "\u559c\u6b22\u6211");
                linkedList.add(yp3Var5);
                ys2Var.set(0, linkedList);
                mj6Var.set(5, ys2Var);
            } else {
                p8 p8Var = p8.f96987a;
                StringBuilder sb6 = new StringBuilder("nickname: ");
                FinderContact finderContact = (FinderContact) ((at2) fVar.f66523d).getCustom(1);
                sb6.append(finderContact != null ? finderContact.getNickname() : null);
                sb6.append(", memberTAG: ");
                ys2 ys2Var2 = (ys2) ((at2) fVar.f66523d).getCustom(7);
                sb6.append(ys2Var2 != null && ys2Var2.getInteger(1) == 1);
                sb6.append(", followTAG: ");
                ys2 ys2Var3 = (ys2) ((at2) fVar.f66523d).getCustom(7);
                sb6.append(ys2Var3 != null && ys2Var3.getInteger(2) == 1);
                sb6.append(", item: ");
                ys2 ys2Var4 = (ys2) ((at2) fVar.f66523d).getCustom(7);
                sb6.append((ys2Var4 == null || (list2 = ys2Var4.getList(0)) == null) ? null : Integer.valueOf(list2.size()));
                com.tencent.mm.sdk.platformtools.m2.j("FinderWxProfileManager", sb6.toString(), null);
                ys2 ys2Var5 = (ys2) ((at2) fVar.f66523d).getCustom(7);
                if (ys2Var5 != null && (list = ys2Var5.getList(0)) != null) {
                    int i19 = 0;
                    for (Object obj2 : list) {
                        int i26 = i19 + 1;
                        if (i19 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        p8 p8Var2 = p8.f96987a;
                        com.tencent.mm.sdk.platformtools.m2.j("FinderWxProfileManager", "interaction, index: " + i19 + ", wording: " + ((yp3) obj2).getString(4), null);
                        i19 = i26;
                    }
                }
                mj6Var.set(5, (ys2) ((at2) fVar.f66523d).getCustom(7));
            }
            mj6Var.set(7, (q94) ((at2) fVar.f66523d).getCustom(9));
            s11 s11Var = (s11) mj6Var.getCustom(4);
            if (((s11Var == null || (kdVar = (kd) s11Var.getCustom(0)) == null) ? null : kdVar.f403045e) == null) {
                s11 s11Var2 = (s11) mj6Var.getCustom(4);
                kd kdVar2 = s11Var2 != null ? (kd) s11Var2.getCustom(0) : null;
                if (kdVar2 != null) {
                    oh5 oh5Var = new oh5();
                    oh5Var.c("");
                    kdVar2.f403045e = oh5Var;
                }
            }
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.f119233t9).getValue()).p()).intValue() == 1) {
                mj6Var.set(6, new LinkedList());
                LinkedList list3 = mj6Var.getList(6);
                nj6 nj6Var = new nj6();
                nj6Var.set(0, "testItem1");
                nj6Var.set(1, 6);
                nj6Var.set(2, "https://dldir1v6.qq.com/weixin/checkresupdate/shopicon_51fca260daa5429ca68962e278c6eef5.png");
                list3.add(nj6Var);
                LinkedList list4 = mj6Var.getList(6);
                nj6 nj6Var2 = new nj6();
                nj6Var2.set(0, "testItem2");
                nj6Var2.set(1, 1);
                nj6Var2.set(2, "https://dldir1v6.qq.com/weixin/checkresupdate/shopicon_51fca260daa5429ca68962e278c6eef5.png");
                list4.add(nj6Var2);
                LinkedList list5 = mj6Var.getList(6);
                nj6 nj6Var3 = new nj6();
                nj6Var3.set(0, "testItem3");
                nj6Var3.set(1, 5);
                nj6Var3.set(2, "https://dldir1v6.qq.com/weixin/checkresupdate/shopicon_51fca260daa5429ca68962e278c6eef5.png");
                list5.add(nj6Var3);
            } else {
                mj6Var.set(6, ((at2) fVar.f66523d).getList(8));
            }
            mj6Var.set(8, (rg2) ((at2) fVar.f66523d).getCustom(10));
            p8 p8Var3 = p8.f96987a;
            if (((Number) ((o32.g) ((oh5.n) a20.f119075j1).getValue()).p()).intValue() == 1) {
                k8 k8Var = (k8) p8Var3.c().b(str);
                if (k8Var == null) {
                    k8Var = new k8(null, null);
                }
                com.tencent.mm.sdk.platformtools.c0 c0VarC = p8Var3.c();
                k8Var.f96844a = mj6Var;
                c0VarC.d(str, k8Var);
            } else {
                p8.f96988b.put(str, mj6Var);
            }
            p8.f96990d = ((at2) fVar.f66523d).getInteger(4);
            pp2.m4 m4Var = this.f96879b;
            if (m4Var != null) {
                m4Var.a(mj6Var);
            }
        } else {
            pp2.m4 m4Var2 = this.f96880c;
            if (m4Var2 != null) {
                m4Var2.a(Integer.valueOf(i16));
            }
        }
        if ((fVar.f66520a == 0 && fVar.f66521b == 0) || (i17 = fVar.f66521b) == -5700 || i17 == -5701) {
            p8.f96987a.f(str, kc.e());
        }
        return oh5.f0.f319900a;
    }
}
