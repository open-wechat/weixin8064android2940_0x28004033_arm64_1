package com.tencent.pigeon.flutter_voip;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.b0;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000b\u001a\u00020\fH\u00d6\u0001J\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eJ\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/AcceptParams;", "", "needSwitchToVoice", "", "(Z)V", "getNeedSwitchToVoice", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class AcceptParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean needSwitchToVoice;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/AcceptParams$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_voip/AcceptParams;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final AcceptParams fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            return new AcceptParams(((Boolean) obj).booleanValue());
        }
    }

    public AcceptParams(boolean z16) {
        this.needSwitchToVoice = z16;
    }

    public static /* synthetic */ AcceptParams copy$default(AcceptParams acceptParams, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = acceptParams.needSwitchToVoice;
        }
        return acceptParams.copy(z16);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getNeedSwitchToVoice() {
        return this.needSwitchToVoice;
    }

    public final AcceptParams copy(boolean needSwitchToVoice) {
        return new AcceptParams(needSwitchToVoice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AcceptParams) && this.needSwitchToVoice == ((AcceptParams) other).needSwitchToVoice;
    }

    public final boolean getNeedSwitchToVoice() {
        return this.needSwitchToVoice;
    }

    public int hashCode() {
        return Boolean.hashCode(this.needSwitchToVoice);
    }

    public final List<Object> toList() {
        return b0.c(Boolean.valueOf(this.needSwitchToVoice));
    }

    public String toString() {
        return "AcceptParams(needSwitchToVoice=" + this.needSwitchToVoice + ')';
    }
}
