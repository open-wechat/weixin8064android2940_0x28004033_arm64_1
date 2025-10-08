package fk2;

import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class o2 extends r4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(MMFragmentActivity activity, al2 contextObj) {
        super(activity, contextObj);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
    }

    @Override // fk2.r4
    public JSONObject C0(t4 record) throws JSONException {
        kotlin.jvm.internal.o.g(record, "record");
        JSONObject jSONObject = new JSONObject();
        MMFragmentActivity activity = this.f230517g;
        kotlin.jvm.internal.o.g(activity, "activity");
        int i16 = 1;
        if (activity.getIntent().getIntExtra("key_click_avatar_type", 0) != 1 && activity.getIntent().getIntExtra("key_enter_profile_type", 0) != 11) {
            i16 = activity.getIntent().getBooleanExtra("key_is_from_slide", false) ? 2 : 3;
        }
        jSONObject.put("enter_profile_method", i16);
        return jSONObject;
    }
}
