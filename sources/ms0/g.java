package ms0;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f306482a;

    /* renamed from: b, reason: collision with root package name */
    public final String f306483b;

    /* renamed from: c, reason: collision with root package name */
    public final List f306484c;

    /* renamed from: d, reason: collision with root package name */
    public final List f306485d;

    /* renamed from: e, reason: collision with root package name */
    public final List f306486e;

    public g(String tmplId, String forSearchWording, List exposeMusicIdList, List exposeMusicNameList, List clickedMusicIdList, int i16, kotlin.jvm.internal.i iVar) {
        exposeMusicIdList = (i16 & 4) != 0 ? new ArrayList() : exposeMusicIdList;
        exposeMusicNameList = (i16 & 8) != 0 ? new ArrayList() : exposeMusicNameList;
        clickedMusicIdList = (i16 & 16) != 0 ? new ArrayList() : clickedMusicIdList;
        o.g(tmplId, "tmplId");
        o.g(forSearchWording, "forSearchWording");
        o.g(exposeMusicIdList, "exposeMusicIdList");
        o.g(exposeMusicNameList, "exposeMusicNameList");
        o.g(clickedMusicIdList, "clickedMusicIdList");
        this.f306482a = tmplId;
        this.f306483b = forSearchWording;
        this.f306484c = exposeMusicIdList;
        this.f306485d = exposeMusicNameList;
        this.f306486e = clickedMusicIdList;
    }
}
