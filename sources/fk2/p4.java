package fk2;

import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class p4 extends r4 {

    /* renamed from: w, reason: collision with root package name */
    public long f230554w;

    /* renamed from: x, reason: collision with root package name */
    public int f230555x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(MMFragmentActivity activity, al2 contextObj) {
        super(activity, contextObj);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f230555x = -1;
        this.f230523p = false;
    }

    @Override // fk2.r4
    public JSONObject C0(t4 record) throws JSONException {
        MMFragmentActivity mMFragmentActivity = this.f230517g;
        kotlin.jvm.internal.o.g(record, "record");
        JSONObject jSONObject = new JSONObject();
        try {
            this.f230554w = mMFragmentActivity.getIntent().getLongExtra("KEY_TOPIC_ID", 0L);
            String stringExtra = mMFragmentActivity.getIntent().getStringExtra("key_topic_title");
            if (stringExtra == null) {
                stringExtra = "";
            }
            jSONObject.put("topicid", ah0.v.t(this.f230554w));
            jSONObject.put("topictab", this.f230555x);
            jSONObject.put("topictag", stringExtra);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderTopicTwoFeedFlowReporter", e16.getMessage(), null);
        }
        return jSONObject;
    }

    @Override // fk2.r4
    public void D0(String invokeSource) {
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        if (kotlin.jvm.internal.o.b(invokeSource, "onRelease")) {
            return;
        }
        super.D0(invokeSource);
    }

    @Override // fk2.r4, fk2.o0, h42.d
    public void o0() {
        super.o0();
        com.tencent.mm.sdk.platformtools.m2.j("FinderTopicTwoFeedFlowReporter", "onRelease", null);
    }

    @Override // fk2.r4, fk2.o0
    public void x0() {
        if (this.f230523p) {
            super.x0();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderTopicTwoFeedFlowReporter", "onInvisible", null);
        }
    }
}
