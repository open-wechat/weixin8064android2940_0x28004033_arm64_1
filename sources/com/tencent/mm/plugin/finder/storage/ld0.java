package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.g14;
import wq4.h14;
import wq4.mo0;

/* loaded from: classes2.dex */
public final class ld0 extends kd0 {
    public boolean Z;

    /* renamed from: l1 */
    public boolean f119979l1;

    /* renamed from: p0 */
    public LinkedList f119980p0;

    /* renamed from: p1 */
    public int f119981p1;

    /* renamed from: x0 */
    public String f119982x0;

    /* renamed from: y0 */
    public String f119983y0;

    public ld0() {
        mo0 mo0Var = new mo0();
        mo0Var.set(1, new FinderCommentInfo());
        mo0Var.set(2, new g14());
        mo0Var.set(3, new h14());
        this.field_actionInfo = mo0Var;
        this.f119980p0 = new LinkedList();
        this.f119982x0 = "";
        this.f119983y0 = "";
    }

    public final FinderCommentInfo D0() {
        FinderCommentInfo finderCommentInfo = (FinderCommentInfo) this.field_actionInfo.getCustom(1);
        return finderCommentInfo == null ? new FinderCommentInfo() : finderCommentInfo;
    }

    public final wq4.z20 E0() {
        return D0().getContent_info();
    }

    public final int F0() {
        return D0().getContent_type();
    }

    public final long G0() {
        return D0().getCreatetime();
    }

    public final int I0() {
        return D0().getDisplayFlag();
    }

    public final int J0() {
        return D0().getExpandCommentCount();
    }

    public final int K0() {
        return this.field_failedFlag;
    }

    public final String L0() {
        return this.f119983y0;
    }

    public final long O0() {
        return this.field_feedId;
    }

    public final int P0() {
        LinkedList list;
        LinkedList list2;
        LinkedList list3;
        wq4.f30 f30VarQ0 = Q0();
        Object obj = null;
        if (f30VarQ0 != null && (list3 = f30VarQ0.getList(0)) != null) {
            Iterator it = list3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (kotlin.jvm.internal.o.b(((wq4.c30) next).getString(0), nt0.w1.s())) {
                    obj = next;
                    break;
                }
            }
            obj = (wq4.c30) obj;
        }
        if (obj != null) {
            wq4.f30 f30VarQ02 = Q0();
            int size = ((f30VarQ02 == null || (list2 = f30VarQ02.getList(0)) == null) ? 0 : list2.size()) - 1;
            if (size < 0) {
                return 0;
            }
            return size;
        }
        wq4.f30 f30VarQ03 = Q0();
        if (f30VarQ03 == null || (list = f30VarQ03.getList(0)) == null) {
            return 0;
        }
        return list.size();
    }

    public final wq4.f30 Q0() {
        return D0().getFriend_recommend_list();
    }

    public final String R0() {
        FinderContact author_contact = D0().getAuthor_contact();
        if (author_contact != null) {
            return b32.d.h(author_contact, null, false, 3, null).getAvatarUrl();
        }
        String headUrl = D0().getHeadUrl();
        return headUrl == null ? "" : headUrl;
    }

    public final LinkedList S0() {
        return D0().getLevelTwoComment();
    }

    public final LinkedList V0() {
        return this.field_actionInfo.getList(11);
    }

    public final String W0() {
        FinderContact author_contact = D0().getAuthor_contact();
        if (author_contact != null) {
            return b32.d.h(author_contact, null, false, 3, null).G0();
        }
        String nickname = D0().getNickname();
        return nickname == null ? "" : nickname;
    }

    public final long Y0() {
        return D0().getReplyCommentId();
    }

    public final String Z0() {
        FinderContact reply_contact = D0().getReply_contact();
        if (reply_contact != null) {
            return b32.d.h(reply_contact, null, false, 3, null).G0();
        }
        String replyNickname = D0().getReplyNickname();
        return replyNickname == null ? "" : replyNickname;
    }

    public final String c1() {
        String reply_username = D0().getReply_username();
        return reply_username == null ? "" : reply_username;
    }

    public final long d1() {
        return this.field_actionInfo.getLong(4);
    }

    public final String e1() {
        String username = D0().getUsername();
        return username == null ? "" : username;
    }

    public final boolean f1() {
        return D0().getComment_type() == 1;
    }

    public final boolean g1(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return kotlin.jvm.internal.o.b(np2.c.e(context), e1()) || kotlin.jvm.internal.o.b(nt0.w1.s(), e1());
    }

    public final wq4.mj getBizInfo() {
        FinderContact author_contact = D0().getAuthor_contact();
        if (author_contact != null) {
            return b32.d.a(b32.d.h(author_contact, null, false, 3, null), false);
        }
        return null;
    }

    public final String getClientId() {
        String client_id = D0().getClient_id();
        return client_id == null ? "" : client_id;
    }

    public final int getLikeCount() {
        return D0().getLikeCount();
    }

    public final int getLikeFlag() {
        return D0().getLikeFlag();
    }

    public final boolean h1() {
        int i16 = this.field_state;
        return (i16 == 3 || i16 == 1 || i16 == -1) ? false : true;
    }

    public final boolean i1() {
        return j42.x.a(I0());
    }

    public final String j() {
        String content = D0().getContent();
        return content == null ? "" : content;
    }

    public final boolean l1() {
        return (I0() & 128) != 0;
    }

    public final boolean m1() {
        return (I0() & 2) != 0;
    }

    public final boolean p1() {
        return D0().getComment_type() == 2;
    }

    public final boolean r1() {
        return f1() || p1();
    }

    public final boolean t1() {
        if (F0() != 5) {
            return false;
        }
        wq4.j30 ref_product_jump_info = D0().getRef_product_jump_info();
        if (!((ref_product_jump_info != null ? (FinderJumpInfo) ref_product_jump_info.getCustom(1) : null) == null)) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("LocalFinderCommentObject", "type is refProduct but empty refProduct jumpInfo with comment:".concat(ah0.v.t(y0())), null);
        return false;
    }

    public String toString() {
        String strSubstring;
        String str = "field_commentInfo{commentId:" + D0().getCommentId() + ", displayid:" + Long.valueOf(D0().getDisplayid()) + " try_count " + this.field_tryCount + " conetent:%s}";
        Object[] objArr = new Object[1];
        String content = D0().getContent();
        if (content != null) {
            strSubstring = content.substring(0, Math.min(content.length(), 2));
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        objArr[0] = strSubstring;
        String str2 = String.format(str, Arrays.copyOf(objArr, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        return str2;
    }

    public final void u1(int i16) {
        D0().setDisplayFlag(i16);
    }

    public final void v1(long j16) {
        this.field_actionInfo.set(4, Long.valueOf(j16));
    }

    public final long y0() {
        return D0().getCommentId();
    }
}
