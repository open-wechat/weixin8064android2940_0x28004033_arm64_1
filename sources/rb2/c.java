package rb2;

import java.util.LinkedList;
import wq4.ma4;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final ma4 f343936a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f343937b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f343938c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f343939d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f343940e;

    public c(ma4 anchorSelfMicInfo, LinkedList micInfoList, LinkedList selfAudioMicInfoList, LinkedList otherLiveMicInfoList, LinkedList unrecognizedAudienceMicInfoList) {
        kotlin.jvm.internal.o.g(anchorSelfMicInfo, "anchorSelfMicInfo");
        kotlin.jvm.internal.o.g(micInfoList, "micInfoList");
        kotlin.jvm.internal.o.g(selfAudioMicInfoList, "selfAudioMicInfoList");
        kotlin.jvm.internal.o.g(otherLiveMicInfoList, "otherLiveMicInfoList");
        kotlin.jvm.internal.o.g(unrecognizedAudienceMicInfoList, "unrecognizedAudienceMicInfoList");
        this.f343936a = anchorSelfMicInfo;
        this.f343937b = micInfoList;
        this.f343938c = selfAudioMicInfoList;
        this.f343939d = otherLiveMicInfoList;
        this.f343940e = unrecognizedAudienceMicInfoList;
    }
}
