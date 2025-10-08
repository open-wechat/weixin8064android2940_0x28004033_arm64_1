package com.tencent.mm.plugin.finder.view;

import android.text.SpannableString;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import java.util.List;

/* loaded from: classes2.dex */
public final class id {

    /* renamed from: a, reason: collision with root package name */
    public final SpannableString f124344a;

    /* renamed from: b, reason: collision with root package name */
    public final String f124345b;

    /* renamed from: c, reason: collision with root package name */
    public final FinderAuthInfo f124346c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f124347d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f124348e;

    /* renamed from: f, reason: collision with root package name */
    public final List f124349f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f124350g;

    /* renamed from: h, reason: collision with root package name */
    public final List f124351h;

    /* renamed from: i, reason: collision with root package name */
    public final int f124352i;

    /* renamed from: j, reason: collision with root package name */
    public final int f124353j;

    public id(SpannableString nickname, String timeString, FinderAuthInfo finderAuthInfo, boolean z16, boolean z17, List list, boolean z18, List list2, int i16, int i17) {
        kotlin.jvm.internal.o.g(nickname, "nickname");
        kotlin.jvm.internal.o.g(timeString, "timeString");
        this.f124344a = nickname;
        this.f124345b = timeString;
        this.f124346c = finderAuthInfo;
        this.f124347d = z16;
        this.f124348e = z17;
        this.f124349f = list;
        this.f124350g = z18;
        this.f124351h = list2;
        this.f124352i = i16;
        this.f124353j = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id)) {
            return false;
        }
        id idVar = (id) obj;
        return kotlin.jvm.internal.o.b(this.f124344a, idVar.f124344a) && kotlin.jvm.internal.o.b(this.f124345b, idVar.f124345b) && kotlin.jvm.internal.o.b(this.f124346c, idVar.f124346c) && this.f124347d == idVar.f124347d && this.f124348e == idVar.f124348e && kotlin.jvm.internal.o.b(this.f124349f, idVar.f124349f) && this.f124350g == idVar.f124350g && kotlin.jvm.internal.o.b(this.f124351h, idVar.f124351h) && this.f124352i == idVar.f124352i && this.f124353j == idVar.f124353j;
    }

    public int hashCode() {
        int iHashCode = ((this.f124344a.hashCode() * 31) + this.f124345b.hashCode()) * 31;
        FinderAuthInfo finderAuthInfo = this.f124346c;
        int iHashCode2 = (((((iHashCode + (finderAuthInfo == null ? 0 : finderAuthInfo.hashCode())) * 31) + Boolean.hashCode(this.f124347d)) * 31) + Boolean.hashCode(this.f124348e)) * 31;
        List list = this.f124349f;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.f124350g)) * 31;
        List list2 = this.f124351h;
        return ((((iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + Integer.hashCode(this.f124352i)) * 31) + Integer.hashCode(this.f124353j);
    }

    public String toString() {
        return "FinderMentionTitleData(nickname=" + ((Object) this.f124344a) + ", timeString=" + this.f124345b + ", authInfo=" + this.f124346c + ", showFinderLogo=" + this.f124347d + ", showFollowBtn=" + this.f124348e + ", interactionLabels=" + this.f124349f + ", isOverlap=" + this.f124350g + ", aggregatedContactList=" + this.f124351h + ", aggregatedCount=" + this.f124352i + ", mentionType=" + this.f124353j + ')';
    }
}
