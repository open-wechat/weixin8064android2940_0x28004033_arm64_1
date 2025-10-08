package fm2;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import j42.x;
import java.util.Arrays;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import wq4.g14;
import wq4.h14;
import wq4.mj;
import wq4.mo0;

/* loaded from: classes2.dex */
public final class c extends b {
    public em2.b P;
    public LinkedList Q;

    public c() {
        mo0 mo0Var = new mo0();
        mo0Var.set(1, new FinderCommentInfo());
        mo0Var.set(2, new g14());
        mo0Var.set(3, new h14());
        this.field_actionInfo = mo0Var;
        this.Q = new LinkedList();
    }

    public final FinderCommentInfo D0() {
        FinderCommentInfo finderCommentInfo = (FinderCommentInfo) this.field_actionInfo.getCustom(1);
        return finderCommentInfo == null ? new FinderCommentInfo() : finderCommentInfo;
    }

    public final int E0() {
        return D0().getDisplayFlag();
    }

    public final long F0() {
        return D0().getDisplayid();
    }

    public final int G0() {
        return D0().getExpandCommentCount();
    }

    public final String I0() {
        FinderContact author_contact = D0().getAuthor_contact();
        if (author_contact != null) {
            return b32.d.h(author_contact, null, false, 3, null).getAvatarUrl();
        }
        String headUrl = D0().getHeadUrl();
        return headUrl == null ? "" : headUrl;
    }

    public final LinkedList J0() {
        return D0().getLevelTwoComment();
    }

    public final String K0() {
        FinderContact author_contact = D0().getAuthor_contact();
        if (author_contact != null) {
            return b32.d.h(author_contact, null, false, 3, null).G0();
        }
        String nickname = D0().getNickname();
        return nickname == null ? "" : nickname;
    }

    public final long L0() {
        return D0().getReplyCommentId();
    }

    public final String O0() {
        FinderContact reply_contact = D0().getReply_contact();
        if (reply_contact != null) {
            return b32.d.h(reply_contact, null, false, 3, null).G0();
        }
        String replyNickname = D0().getReplyNickname();
        return replyNickname == null ? "" : replyNickname;
    }

    public final String P0() {
        String reply_username = D0().getReply_username();
        return reply_username == null ? "" : reply_username;
    }

    public final long Q0() {
        return this.field_actionInfo.getLong(4);
    }

    public final String R0() {
        String username = D0().getUsername();
        return username == null ? "" : username;
    }

    public final boolean S0() {
        return x.a(E0());
    }

    public final mj getBizInfo() {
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

    public final String j() {
        String content = D0().getContent();
        return content == null ? "" : content;
    }

    public String toString() {
        String strSubstring;
        String str = "field_commentInfo{commentId:" + D0().getCommentId() + ", displayid:" + Long.valueOf(D0().getDisplayid()) + " try_count " + this.field_tryCount + " conetent:%s}";
        Object[] objArr = new Object[1];
        String content = D0().getContent();
        if (content != null) {
            strSubstring = content.substring(0, Math.min(content.length(), 2));
            o.f(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        objArr[0] = strSubstring;
        String str2 = String.format(str, Arrays.copyOf(objArr, 1));
        o.f(str2, "format(...)");
        return str2;
    }

    public final long y0() {
        return D0().getCommentId();
    }
}
