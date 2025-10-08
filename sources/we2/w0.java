package we2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Map;

/* loaded from: classes.dex */
public final class w0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f391444a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f391445b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f391446c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f391447d;

    public w0(View view, Context context, BaseFinderFeed baseFinderFeed, float f16) {
        this.f391444a = view;
        this.f391445b = context;
        this.f391446c = baseFinderFeed;
        this.f391447d = f16;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String sessionBuffer;
        FinderItem feedObject;
        FinderObject feedObject2;
        FinderItem feedObject3;
        TextView textView = (TextView) this.f391444a.findViewById(R.id.qgl);
        boolean zB = kotlin.jvm.internal.o.b(textView != null ? textView.getText() : null, this.f391445b.getResources().getString(R.string.lqi));
        oh5.l[] lVarArr = new oh5.l[4];
        BaseFinderFeed baseFinderFeed = this.f391446c;
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t((baseFinderFeed == null || (feedObject3 = baseFinderFeed.getFeedObject()) == null) ? 0L : feedObject3.getId()));
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (sessionBuffer = feedObject2.getSessionBuffer()) == null) {
            sessionBuffer = "";
        }
        lVarArr[1] = new oh5.l("session_buffer", sessionBuffer);
        lVarArr[2] = new oh5.l("click_playpercent", Float.valueOf(this.f391447d));
        lVarArr[3] = new oh5.l("watch_later_status", Integer.valueOf(zB ? 1 : 0));
        return ph5.c1.j(lVarArr);
    }
}
