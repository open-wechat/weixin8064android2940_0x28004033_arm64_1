package fk2;

import android.content.res.Resources;
import com.tencent.mm.autogen.mmdata.rpt.FinderPostStruct;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f230347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFeedReportObject f230348e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e30 f230349f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderItem f230350g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(boolean z16, FinderFeedReportObject finderFeedReportObject, e30 e30Var, FinderItem finderItem) {
        super(0);
        this.f230347d = z16;
        this.f230348e = finderFeedReportObject;
        this.f230349f = e30Var;
        this.f230350g = finderItem;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        FinderFeedReportObject finderFeedReportObject = this.f230348e;
        finderFeedReportObject.getEnterScene();
        finderFeedReportObject.getSourceEnterScene();
        ah0.v.t(this.f230349f.field_objectId);
        ah0.v.t(this.f230350g.getId());
        FinderPostStruct finderPostStruct = new FinderPostStruct();
        k2.f230402a.d(finderPostStruct, 3, this.f230347d ? 4 : 5, this.f230348e, this.f230350g, true);
        finderPostStruct.k();
        ((f3) bv4.n0.c(f3.class)).Dg(finderPostStruct);
        return oh5.f0.f319900a;
    }
}
