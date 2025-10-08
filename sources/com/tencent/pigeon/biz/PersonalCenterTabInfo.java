package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B%\u0012\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ.\u0010\u000f\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/pigeon/biz/PersonalCenterTabInfo;", "", "groupList", "", "Lcom/tencent/pigeon/biz/PersonalCenterGroupInfo;", "interactiveIdentityEnable", "", "(Ljava/util/List;Ljava/lang/Boolean;)V", "getGroupList", "()Ljava/util/List;", "getInteractiveIdentityEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/util/List;Ljava/lang/Boolean;)Lcom/tencent/pigeon/biz/PersonalCenterTabInfo;", "equals", "other", "hashCode", "", "toList", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class PersonalCenterTabInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<PersonalCenterGroupInfo> groupList;
    private final Boolean interactiveIdentityEnable;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/PersonalCenterTabInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/PersonalCenterTabInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final PersonalCenterTabInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new PersonalCenterTabInfo((List) list.get(0), (Boolean) list.get(1));
        }
    }

    public PersonalCenterTabInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PersonalCenterTabInfo copy$default(PersonalCenterTabInfo personalCenterTabInfo, List list, Boolean bool, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            list = personalCenterTabInfo.groupList;
        }
        if ((i16 & 2) != 0) {
            bool = personalCenterTabInfo.interactiveIdentityEnable;
        }
        return personalCenterTabInfo.copy(list, bool);
    }

    public final List<PersonalCenterGroupInfo> component1() {
        return this.groupList;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getInteractiveIdentityEnable() {
        return this.interactiveIdentityEnable;
    }

    public final PersonalCenterTabInfo copy(List<PersonalCenterGroupInfo> groupList, Boolean interactiveIdentityEnable) {
        return new PersonalCenterTabInfo(groupList, interactiveIdentityEnable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalCenterTabInfo)) {
            return false;
        }
        PersonalCenterTabInfo personalCenterTabInfo = (PersonalCenterTabInfo) other;
        return o.b(this.groupList, personalCenterTabInfo.groupList) && o.b(this.interactiveIdentityEnable, personalCenterTabInfo.interactiveIdentityEnable);
    }

    public final List<PersonalCenterGroupInfo> getGroupList() {
        return this.groupList;
    }

    public final Boolean getInteractiveIdentityEnable() {
        return this.interactiveIdentityEnable;
    }

    public int hashCode() {
        List<PersonalCenterGroupInfo> list = this.groupList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.interactiveIdentityEnable;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.groupList, this.interactiveIdentityEnable);
    }

    public String toString() {
        return "PersonalCenterTabInfo(groupList=" + this.groupList + ", interactiveIdentityEnable=" + this.interactiveIdentityEnable + ')';
    }

    public PersonalCenterTabInfo(List<PersonalCenterGroupInfo> list, Boolean bool) {
        this.groupList = list;
        this.interactiveIdentityEnable = bool;
    }

    public /* synthetic */ PersonalCenterTabInfo(List list, Boolean bool, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : list, (i16 & 2) != 0 ? null : bool);
    }
}
