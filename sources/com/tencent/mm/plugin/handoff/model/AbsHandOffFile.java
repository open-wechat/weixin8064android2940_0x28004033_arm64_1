package com.tencent.mm.plugin.handoff.model;

import android.os.Parcel;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import nx2.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/handoff/model/AbsHandOffFile;", "Lcom/tencent/mm/plugin/handoff/model/HandOff;", "Companion", "nx2/a", "handoff-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public abstract class AbsHandOffFile extends HandOff {
    public static final a Companion = new a(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsHandOffFile(Parcel source) {
        super(source);
        o.g(source, "source");
    }

    public abstract int getFileStatus();

    public abstract String getFullPath();

    public abstract long getSize();

    public abstract void saveToMultiTaskInfo(MultiTaskInfo multiTaskInfo);

    public abstract void setFileStatus(int i16);

    public abstract void setFullPath(String str);

    public abstract void setSource(int i16);

    /* JADX WARN: Illegal instructions before constructor call */
    public AbsHandOffFile(int i16, String from, String to5, String key, String str, long j16, int i17, i iVar) {
        String id6;
        if ((i17 & 16) != 0) {
            String string = UUID.randomUUID().toString();
            o.f(string, "toString(...)");
            id6 = string;
        } else {
            id6 = str;
        }
        long jCurrentTimeMillis = (i17 & 32) != 0 ? System.currentTimeMillis() : j16;
        o.g(from, "from");
        o.g(to5, "to");
        o.g(key, "key");
        o.g(id6, "id");
        super(i16, from, to5, key, id6, jCurrentTimeMillis, null, 64, null);
    }
}
