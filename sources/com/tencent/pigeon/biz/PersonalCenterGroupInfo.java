package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.b0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\u0012\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\u00c6\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/pigeon/biz/PersonalCenterGroupInfo;", "", "cellList", "", "Lcom/tencent/pigeon/biz/PersonalCenterSingleTabInfo;", "(Ljava/util/List;)V", "getCellList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toList", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class PersonalCenterGroupInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<PersonalCenterSingleTabInfo> cellList;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/PersonalCenterGroupInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/PersonalCenterGroupInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final PersonalCenterGroupInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new PersonalCenterGroupInfo((List) list.get(0));
        }
    }

    public PersonalCenterGroupInfo() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PersonalCenterGroupInfo copy$default(PersonalCenterGroupInfo personalCenterGroupInfo, List list, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            list = personalCenterGroupInfo.cellList;
        }
        return personalCenterGroupInfo.copy(list);
    }

    public final List<PersonalCenterSingleTabInfo> component1() {
        return this.cellList;
    }

    public final PersonalCenterGroupInfo copy(List<PersonalCenterSingleTabInfo> cellList) {
        return new PersonalCenterGroupInfo(cellList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PersonalCenterGroupInfo) && o.b(this.cellList, ((PersonalCenterGroupInfo) other).cellList);
    }

    public final List<PersonalCenterSingleTabInfo> getCellList() {
        return this.cellList;
    }

    public int hashCode() {
        List<PersonalCenterSingleTabInfo> list = this.cellList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final List<Object> toList() {
        return b0.c(this.cellList);
    }

    public String toString() {
        return "PersonalCenterGroupInfo(cellList=" + this.cellList + ')';
    }

    public PersonalCenterGroupInfo(List<PersonalCenterSingleTabInfo> list) {
        this.cellList = list;
    }

    public /* synthetic */ PersonalCenterGroupInfo(List list, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : list);
    }
}
