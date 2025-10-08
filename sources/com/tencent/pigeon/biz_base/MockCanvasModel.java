package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/pigeon/biz_base/MockCanvasModel;", "", "frameSetName", "", "frameSetData", "(Ljava/lang/String;Ljava/lang/String;)V", "getFrameSetData", "()Ljava/lang/String;", "getFrameSetName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class MockCanvasModel {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String frameSetData;
    private final String frameSetName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/MockCanvasModel$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/MockCanvasModel;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MockCanvasModel fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new MockCanvasModel((String) list.get(0), (String) list.get(1));
        }
    }

    public MockCanvasModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ MockCanvasModel copy$default(MockCanvasModel mockCanvasModel, String str, String str2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = mockCanvasModel.frameSetName;
        }
        if ((i16 & 2) != 0) {
            str2 = mockCanvasModel.frameSetData;
        }
        return mockCanvasModel.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFrameSetName() {
        return this.frameSetName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFrameSetData() {
        return this.frameSetData;
    }

    public final MockCanvasModel copy(String frameSetName, String frameSetData) {
        return new MockCanvasModel(frameSetName, frameSetData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MockCanvasModel)) {
            return false;
        }
        MockCanvasModel mockCanvasModel = (MockCanvasModel) other;
        return o.b(this.frameSetName, mockCanvasModel.frameSetName) && o.b(this.frameSetData, mockCanvasModel.frameSetData);
    }

    public final String getFrameSetData() {
        return this.frameSetData;
    }

    public final String getFrameSetName() {
        return this.frameSetName;
    }

    public int hashCode() {
        String str = this.frameSetName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.frameSetData;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.frameSetName, this.frameSetData);
    }

    public String toString() {
        return "MockCanvasModel(frameSetName=" + this.frameSetName + ", frameSetData=" + this.frameSetData + ')';
    }

    public MockCanvasModel(String str, String str2) {
        this.frameSetName = str;
        this.frameSetData = str2;
    }

    public /* synthetic */ MockCanvasModel(String str, String str2, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2);
    }
}
