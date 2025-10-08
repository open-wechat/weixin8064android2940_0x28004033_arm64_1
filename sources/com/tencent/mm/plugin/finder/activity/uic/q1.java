package com.tencent.mm.plugin.finder.activity.uic;

import android.content.res.Resources;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ka;

/* loaded from: classes2.dex */
public class q1 extends b22.n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // b22.n, b22.q
    public void B3(int i16, String str) throws Resources.NotFoundException {
        super.B3(i16, str);
        e22.b bVar = new e22.b(getActivity());
        bVar.b();
        bVar.a(i16, str);
        if (i16 == -4058) {
            FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
            long longExtra = bVar.f218013a.getIntent().getLongExtra("key_feed_ref_id", 0L);
            ka kaVar = feedUpdateEvent.f51600g;
            kaVar.f213389a = longExtra;
            kaVar.f213390b = 13;
            feedUpdateEvent.e();
        }
    }

    @Override // b22.n, b22.q
    public void C3(int i16, String str) {
        super.C3(i16, str);
        m2.j("FinderActivityTipsUIC", "responseCode:" + i16 + ", errMsg:" + str, null);
        if (getActivity().isFinishing()) {
            return;
        }
        getActivity().finish();
    }

    @Override // b22.n
    public void K3() {
        FrameLayout frameLayoutJ3;
        super.K3();
        if (x8.K0(getIntent().getStringExtra("key_cover_url")) || (frameLayoutJ3 = J3()) == null) {
            return;
        }
        frameLayoutJ3.setBackground(getResources().getDrawable(R.drawable.awq));
    }
}
