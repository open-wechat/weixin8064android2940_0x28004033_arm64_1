package com.tencent.pigeon.flutter_voip;

import gl.d4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eJ\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f\u00a8\u0006!"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/UserInfoParams;", "", d4.COL_USERNAME, "", "avatarPath", "displayName", "gender", "isOpenIM", "", "subName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getAvatarPath", "()Ljava/lang/String;", "getDisplayName", "getGender", "()Z", "getSubName", "getUsername", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class UserInfoParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String avatarPath;
    private final String displayName;
    private final String gender;
    private final boolean isOpenIM;
    private final String subName;
    private final String username;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/UserInfoParams$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_voip/UserInfoParams;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final UserInfoParams fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj2;
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            String str3 = (String) obj3;
            Object obj4 = list.get(3);
            o.e(obj4, "null cannot be cast to non-null type kotlin.String");
            String str4 = (String) obj4;
            Object obj5 = list.get(4);
            o.e(obj5, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
            Object obj6 = list.get(5);
            o.e(obj6, "null cannot be cast to non-null type kotlin.String");
            return new UserInfoParams(str, str2, str3, str4, zBooleanValue, (String) obj6);
        }
    }

    public UserInfoParams(String username, String avatarPath, String displayName, String gender, boolean z16, String subName) {
        o.g(username, "username");
        o.g(avatarPath, "avatarPath");
        o.g(displayName, "displayName");
        o.g(gender, "gender");
        o.g(subName, "subName");
        this.username = username;
        this.avatarPath = avatarPath;
        this.displayName = displayName;
        this.gender = gender;
        this.isOpenIM = z16;
        this.subName = subName;
    }

    public static /* synthetic */ UserInfoParams copy$default(UserInfoParams userInfoParams, String str, String str2, String str3, String str4, boolean z16, String str5, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = userInfoParams.username;
        }
        if ((i16 & 2) != 0) {
            str2 = userInfoParams.avatarPath;
        }
        String str6 = str2;
        if ((i16 & 4) != 0) {
            str3 = userInfoParams.displayName;
        }
        String str7 = str3;
        if ((i16 & 8) != 0) {
            str4 = userInfoParams.gender;
        }
        String str8 = str4;
        if ((i16 & 16) != 0) {
            z16 = userInfoParams.isOpenIM;
        }
        boolean z17 = z16;
        if ((i16 & 32) != 0) {
            str5 = userInfoParams.subName;
        }
        return userInfoParams.copy(str, str6, str7, str8, z17, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAvatarPath() {
        return this.avatarPath;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsOpenIM() {
        return this.isOpenIM;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSubName() {
        return this.subName;
    }

    public final UserInfoParams copy(String username, String avatarPath, String displayName, String gender, boolean isOpenIM, String subName) {
        o.g(username, "username");
        o.g(avatarPath, "avatarPath");
        o.g(displayName, "displayName");
        o.g(gender, "gender");
        o.g(subName, "subName");
        return new UserInfoParams(username, avatarPath, displayName, gender, isOpenIM, subName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfoParams)) {
            return false;
        }
        UserInfoParams userInfoParams = (UserInfoParams) other;
        return o.b(this.username, userInfoParams.username) && o.b(this.avatarPath, userInfoParams.avatarPath) && o.b(this.displayName, userInfoParams.displayName) && o.b(this.gender, userInfoParams.gender) && this.isOpenIM == userInfoParams.isOpenIM && o.b(this.subName, userInfoParams.subName);
    }

    public final String getAvatarPath() {
        return this.avatarPath;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getSubName() {
        return this.subName;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return (((((((((this.username.hashCode() * 31) + this.avatarPath.hashCode()) * 31) + this.displayName.hashCode()) * 31) + this.gender.hashCode()) * 31) + Boolean.hashCode(this.isOpenIM)) * 31) + this.subName.hashCode();
    }

    public final boolean isOpenIM() {
        return this.isOpenIM;
    }

    public final List<Object> toList() {
        return c0.i(this.username, this.avatarPath, this.displayName, this.gender, Boolean.valueOf(this.isOpenIM), this.subName);
    }

    public String toString() {
        return "UserInfoParams(username=" + this.username + ", avatarPath=" + this.avatarPath + ", displayName=" + this.displayName + ", gender=" + this.gender + ", isOpenIM=" + this.isOpenIM + ", subName=" + this.subName + ')';
    }
}
