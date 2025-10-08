package com.tencent.pigeon.flutter_voip_status;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.b0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ\t\u0010\u0010\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/pigeon/flutter_voip_status/GetTextStatusImageFileResponse;", "", ConstantsKinda.INTENT_LITEAPP_PATH, "", "(Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class GetTextStatusImageFileResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String path;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_voip_status/GetTextStatusImageFileResponse$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_voip_status/GetTextStatusImageFileResponse;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final GetTextStatusImageFileResponse fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new GetTextStatusImageFileResponse((String) list.get(0));
        }
    }

    public GetTextStatusImageFileResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GetTextStatusImageFileResponse copy$default(GetTextStatusImageFileResponse getTextStatusImageFileResponse, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = getTextStatusImageFileResponse.path;
        }
        return getTextStatusImageFileResponse.copy(str);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final GetTextStatusImageFileResponse copy(String path) {
        return new GetTextStatusImageFileResponse(path);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetTextStatusImageFileResponse) && o.b(this.path, ((GetTextStatusImageFileResponse) other).path);
    }

    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        String str = this.path;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final List<Object> toList() {
        return b0.c(this.path);
    }

    public String toString() {
        return "GetTextStatusImageFileResponse(path=" + this.path + ')';
    }

    public GetTextStatusImageFileResponse(String str) {
        this.path = str;
    }

    public /* synthetic */ GetTextStatusImageFileResponse(String str, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str);
    }
}
