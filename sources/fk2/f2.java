package fk2;

import android.content.res.Resources;
import com.tencent.mm.autogen.mmdata.rpt.FinderPostStruct;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedReportObject f230310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f230311e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(FinderFeedReportObject finderFeedReportObject, FinderItem finderItem) {
        super(0);
        this.f230310d = finderFeedReportObject;
        this.f230311e = finderItem;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        FinderFeedReportObject finderFeedReportObject = this.f230310d;
        finderFeedReportObject.getVideoMusicId();
        finderFeedReportObject.getSoundTrackType();
        finderFeedReportObject.getLikeMusicFeedId();
        FinderPostStruct finderPostStruct = new FinderPostStruct();
        k2.e(k2.f230402a, finderPostStruct, 2, 3, this.f230310d, this.f230311e, false, 32, null);
        finderPostStruct.k();
        ((f3) bv4.n0.c(f3.class)).Dg(finderPostStruct);
        return oh5.f0.f319900a;
    }
}
