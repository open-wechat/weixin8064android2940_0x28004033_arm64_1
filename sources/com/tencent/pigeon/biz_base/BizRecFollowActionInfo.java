package com.tencent.pigeon.biz_base;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizRecFollowActionInfo;", "", d4.COL_USERNAME, "", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", "articleUrl", "(Ljava/lang/String;JLjava/lang/String;)V", "getArticleUrl", "()Ljava/lang/String;", "getScene", "()J", "getUsername", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizRecFollowActionInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String articleUrl;
    private final long scene;
    private final String username;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizRecFollowActionInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/BizRecFollowActionInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizRecFollowActionInfo fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Object obj2 = list.get(1);
            if (obj2 instanceof Integer) {
                jLongValue = ((Number) obj2).intValue();
            } else {
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj2).longValue();
            }
            return new BizRecFollowActionInfo(str, jLongValue, (String) list.get(2));
        }
    }

    public BizRecFollowActionInfo(String username, long j16, String str) {
        o.g(username, "username");
        this.username = username;
        this.scene = j16;
        this.articleUrl = str;
    }

    public static /* synthetic */ BizRecFollowActionInfo copy$default(BizRecFollowActionInfo bizRecFollowActionInfo, String str, long j16, String str2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = bizRecFollowActionInfo.username;
        }
        if ((i16 & 2) != 0) {
            j16 = bizRecFollowActionInfo.scene;
        }
        if ((i16 & 4) != 0) {
            str2 = bizRecFollowActionInfo.articleUrl;
        }
        return bizRecFollowActionInfo.copy(str, j16, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* renamed from: component2, reason: from getter */
    public final long getScene() {
        return this.scene;
    }

    /* renamed from: component3, reason: from getter */
    public final String getArticleUrl() {
        return this.articleUrl;
    }

    public final BizRecFollowActionInfo copy(String username, long scene, String articleUrl) {
        o.g(username, "username");
        return new BizRecFollowActionInfo(username, scene, articleUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizRecFollowActionInfo)) {
            return false;
        }
        BizRecFollowActionInfo bizRecFollowActionInfo = (BizRecFollowActionInfo) other;
        return o.b(this.username, bizRecFollowActionInfo.username) && this.scene == bizRecFollowActionInfo.scene && o.b(this.articleUrl, bizRecFollowActionInfo.articleUrl);
    }

    public final String getArticleUrl() {
        return this.articleUrl;
    }

    public final long getScene() {
        return this.scene;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        int iHashCode = ((this.username.hashCode() * 31) + Long.hashCode(this.scene)) * 31;
        String str = this.articleUrl;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final List<Object> toList() {
        return c0.i(this.username, Long.valueOf(this.scene), this.articleUrl);
    }

    public String toString() {
        return "BizRecFollowActionInfo(username=" + this.username + ", scene=" + this.scene + ", articleUrl=" + this.articleUrl + ')';
    }

    public /* synthetic */ BizRecFollowActionInfo(String str, long j16, String str2, int i16, i iVar) {
        this(str, j16, (i16 & 4) != 0 ? null : str2);
    }
}
