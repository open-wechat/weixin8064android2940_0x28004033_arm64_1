package x14;

import kotlin.jvm.internal.o;
import wq4.k16;
import wq4.l16;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f419397a;

    /* renamed from: b, reason: collision with root package name */
    public final String f419398b;

    /* renamed from: c, reason: collision with root package name */
    public final int f419399c;

    /* renamed from: d, reason: collision with root package name */
    public final long f419400d;

    /* renamed from: e, reason: collision with root package name */
    public int f419401e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f419402f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f419403g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f419404h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f419405i;

    /* renamed from: j, reason: collision with root package name */
    public final String f419406j;

    /* renamed from: k, reason: collision with root package name */
    public String f419407k;

    /* renamed from: l, reason: collision with root package name */
    public final int f419408l;

    public a() {
        this.f419397a = "";
        this.f419398b = "";
        this.f419406j = "";
        this.f419407k = "";
    }

    public String toString() {
        return "StoryCommentItem(fromUser='" + this.f419397a + "', content='" + this.f419398b + "', createTime=" + this.f419399c + ", commentId=" + this.f419401e + ", isUnread=" + this.f419402f + " )";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(k16 commentDetail) {
        this();
        o.g(commentDetail, "commentDetail");
        this.f419400d = commentDetail.f402803d;
        this.f419399c = commentDetail.f402808i;
        this.f419401e = commentDetail.f402813q;
        String str = commentDetail.f402804e;
        this.f419397a = str == null ? "" : str;
        String str2 = commentDetail.f402809m;
        this.f419398b = str2 == null ? "" : str2;
        this.f419403g = str2 == null || str2.length() == 0;
        this.f419405i = commentDetail.f402816t == 1;
        String str3 = commentDetail.f402805f;
        this.f419406j = str3 != null ? str3 : "";
        this.f419408l = commentDetail.f402812p;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(l16 commentOp) {
        this();
        o.g(commentOp, "commentOp");
        this.f419400d = commentOp.f403650d;
        String str = commentOp.f403652f;
        this.f419397a = str == null ? "" : str;
        String str2 = commentOp.f403654h;
        this.f419398b = str2 == null ? "" : str2;
        this.f419399c = commentOp.f403651e;
        this.f419403g = str2 == null || str2.length() == 0;
        String str3 = commentOp.f403653g;
        this.f419406j = str3 == null ? "" : str3;
        String str4 = commentOp.f403662s;
        this.f419407k = str4 != null ? str4 : "";
        this.f419408l = commentOp.f403663t;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(a storyCommentItem) {
        this();
        o.g(storyCommentItem, "storyCommentItem");
        this.f419397a = storyCommentItem.f419397a;
        this.f419398b = storyCommentItem.f419398b;
        this.f419399c = storyCommentItem.f419399c;
        this.f419400d = storyCommentItem.f419400d;
        this.f419401e = storyCommentItem.f419401e;
        this.f419402f = storyCommentItem.f419402f;
        this.f419403g = storyCommentItem.f419403g;
        this.f419404h = storyCommentItem.f419404h;
        this.f419405i = storyCommentItem.f419405i;
        this.f419406j = storyCommentItem.f419406j;
        this.f419407k = storyCommentItem.f419407k;
        this.f419408l = storyCommentItem.f419408l;
    }
}
