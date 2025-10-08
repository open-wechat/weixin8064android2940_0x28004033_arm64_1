package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.Html5Info;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.dt0;
import wq4.e30;
import wq4.et0;
import wq4.h47;
import wq4.le2;
import wq4.n30;
import wq4.qw3;
import wq4.ri2;
import wq4.rq0;
import wq4.w26;
import wq4.xz0;
import wq4.yz0;
import wq4.z20;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class z3 extends qp2.j {

    /* renamed from: t */
    public final long f235832t;

    /* renamed from: u */
    public final com.tencent.mm.protobuf.g f235833u;

    /* renamed from: v */
    public final ld0 f235834v;

    /* renamed from: w */
    public final boolean f235835w;

    /* renamed from: x */
    public final h47 f235836x;

    /* renamed from: y */
    public sp2.f f235837y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public z3(long r20, java.lang.String r22, int r23, int r24, java.lang.String r25, com.tencent.mm.protobuf.g r26, com.tencent.mm.plugin.finder.storage.ld0 r27, long r28, boolean r30, wq4.al2 r31, int r32, int r33, wq4.h47 r34, int r35, int r36, kotlin.jvm.internal.i r37) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.z3.<init>(long, java.lang.String, int, int, java.lang.String, com.tencent.mm.protobuf.g, com.tencent.mm.plugin.finder.storage.ld0, long, boolean, wq4.al2, int, int, wq4.h47, int, int, kotlin.jvm.internal.i):void");
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return this.f235837y;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        Object next;
        cl2.k kVar;
        FinderItem finderItemH;
        yz0 resp = (yz0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("[onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(" emoji_desc_comment size=");
        sb6.append(resp.getList(11).size());
        sb6.append(" desc_comments size=");
        sb6.append(resp.getList(12).size());
        sb6.append(" resp=");
        sb6.append(resp);
        sb6.append(",half_sheet_info=");
        ri2 ri2Var = (ri2) resp.getCustom(10);
        sb6.append(ri2Var != null ? ri2Var.toString() : null);
        sb6.append("  thread=");
        sb6.append(Thread.currentThread());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetFinderGetCommentList", sb6.toString(), null);
        com.tencent.mm.modelbase.o oVar = this.f66557f;
        int i18 = oVar.f66623d;
        com.tencent.mm.protobuf.f fVar2 = oVar.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetCommentListRequest");
        rq0 rq0Var = (rq0) ((xz0) fVar2).getCustom(1);
        cl2.i iVar = new cl2.i(i18, rq0Var != null ? rq0Var.getLong(5) : 0L);
        le2 le2Var = (le2) resp.getCustom(7);
        long j16 = this.f235832t;
        if (le2Var != null && (finderItemH = (kVar = cl2.k.f24702a).h(j16)) != null) {
            o30 o30Var = FinderItem.Companion;
            FinderObject finderObject = new FinderObject();
            finderObject.parseFrom(finderItemH.getFeedObject().toByteArray());
            zd2 object_extend = finderObject.getObject_extend();
            if (object_extend != null) {
                object_extend.set(12, le2Var);
            }
            kVar.n(o30Var.a(finderObject, 0), iVar);
        }
        if (i16 >= 4) {
            this.f235837y = sp2.f.f357890d;
        }
        if (i16 == 0 && i17 == 0) {
            LinkedList<FinderCommentInfo> list = resp.getList(1);
            kotlin.jvm.internal.o.f(list, "getCommentInfo(...)");
            LinkedList linkedList = new LinkedList();
            for (FinderCommentInfo finderCommentInfo : list) {
                Iterator it = linkedList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((FinderCommentInfo) next).getCommentId() == finderCommentInfo.getCommentId()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next == null) {
                    linkedList.add(finderCommentInfo);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.CgiGetFinderGetCommentList", "filterDuplicate " + finderCommentInfo.getCommentId() + " content " + finderCommentInfo.getContent() + " username " + finderCommentInfo.getUsername(), null);
                }
            }
            resp.set(1, linkedList);
            ld0 ld0Var = this.f235834v;
            if (ld0Var != null) {
                ld0Var.D0().setLastBuffer(resp.getByteString(3));
                if (this.f235835w) {
                    ld0Var.D0().setContinueFlag(resp.getInteger(5));
                } else {
                    ld0Var.D0().setUpContinueFlag(resp.getInteger(4));
                }
            }
            if (((Number) ((o32.g) ((oh5.n) a20.Y8).getValue()).p()).intValue() == 1 && this.f235833u == null && resp.getList(1).size() > 5) {
                LinkedList list2 = resp.getList(1);
                FinderCommentInfo finderCommentInfo2 = new FinderCommentInfo();
                finderCommentInfo2.setCommentId(1111111111L);
                finderCommentInfo2.setComment_type(1);
                finderCommentInfo2.setContent("\u65b0\u5e74\u6253\u5f00\u767e\u4e8b\uff0c\u628a\u4e50\u5e26\u56de\u5bb6\uff01");
                finderCommentInfo2.setHeadUrl("https://p2.itc.cn/q_70/images03/20210602/aba4da2697d3456caeba09726f7b2861.png");
                finderCommentInfo2.setUsername("");
                finderCommentInfo2.setNickname("\u767e\u4e8b\u53ef\u4e50");
                et0 et0Var = new et0();
                FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
                finderJumpInfo.setJumpinfo_type(2);
                Html5Info html5Info = new Html5Info();
                html5Info.setUrl("https://www.baidu.com");
                html5Info.setStyle(1);
                finderJumpInfo.setHtml5_info(html5Info);
                LinkedList<w26> style = finderJumpInfo.getStyle();
                w26 w26Var = new w26();
                w26Var.set(1, 12);
                w26Var.set(2, 2);
                qw3 qw3Var = new qw3();
                qw3Var.set(1, "\u6253\u5f00\u767e\u4e8b\u53ef\u4e50\u5b98\u65b9\u5c0f\u7a0b\u5e8f");
                qw3Var.set(0, "https://dldir1v6.qq.com/weixin/checkresupdate/icons_filled_music_dbffd75457b5423684dbbd330c2e3117.png");
                w26Var.set(5, qw3Var);
                style.add(w26Var);
                et0Var.set(0, finderJumpInfo);
                LinkedList linkedList2 = new LinkedList();
                dt0 dt0Var = new dt0();
                dt0Var.set(0, 21);
                dt0Var.set(1, "\u5185\u5bb9\u91cd\u590d");
                linkedList2.add(dt0Var);
                dt0 dt0Var2 = new dt0();
                dt0Var2.set(0, 22);
                dt0Var2.set(1, "\u4e0d\u559c\u6b22\u8be5\u5e7f\u544a");
                linkedList2.add(dt0Var2);
                dt0 dt0Var3 = new dt0();
                dt0Var3.set(0, 23);
                dt0Var3.set(1, "\u5bf9\u6b64\u5185\u5bb9\u4e0d\u611f\u5174\u8da3");
                linkedList2.add(dt0Var3);
                et0Var.set(6, linkedList2);
                finderCommentInfo2.setAdvertisement_info(et0Var);
                finderCommentInfo2.setContent_type(3);
                z20 z20Var = new z20();
                LinkedList list3 = z20Var.getList(2);
                n30 n30Var = new n30();
                n30Var.set(0, "http://playertest-75538.gzc.vod.tencent-cloud.com/mp4/h264_definition_source/h264_864_486.mp4");
                n30Var.set(4, 1920);
                n30Var.set(5, 1080);
                list3.add(n30Var);
                LinkedList list4 = z20Var.getList(1);
                e30 e30Var = new e30();
                e30Var.set(0, "https://www.smartm.com.tw/data/Images/31/3d/a4/7e/4142152402dc1f8d3d667d5.jpg");
                e30Var.set(2, 1920);
                e30Var.set(3, 1080);
                list4.add(e30Var);
                finderCommentInfo2.setContent_info(z20Var);
                list2.add(5, finderCommentInfo2);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetFinderGetCommentList", "[onCgiBack] feedId=" + j16 + "  size=" + resp.getList(1).size() + ' ', null);
        }
    }
}
