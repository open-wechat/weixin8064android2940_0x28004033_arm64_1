package j52;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Result;
import wq4.k52;
import wq4.s62;
import zd2.q6;

/* loaded from: classes.dex */
public final class h4 extends UIComponent {

    /* renamed from: d */
    public kd2.g0 f277028d;

    /* renamed from: e */
    public k52 f277029e;

    /* renamed from: f */
    public String f277030f;

    /* renamed from: g */
    public final q6 f277031g;

    /* renamed from: h */
    public kotlinx.coroutines.q f277032h;

    /* renamed from: i */
    public int f277033i;

    /* renamed from: m */
    public long f277034m;

    /* renamed from: n */
    public final oh5.g f277035n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f277030f = "";
        this.f277031g = new q6(new tb2.e(null, 1, null));
        this.f277035n = oh5.h.a(new f4(activity));
    }

    public final x3 B3() {
        return (x3) ((oh5.n) this.f277035n).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        StringBuilder sb6 = new StringBuilder("onActivityResult,requestCode:");
        sb6.append(i16);
        sb6.append(",resultCode:");
        sb6.append(i17);
        sb6.append(",face verify result:");
        sb6.append(intent != null ? Integer.valueOf(intent.getIntExtra("FACE_VERIFY_RESULT", 0)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostPendingUIC", sb6.toString(), null);
        if (i16 == 10002) {
            if (i17 == 1) {
                kotlinx.coroutines.q qVar = this.f277032h;
                if (qVar != null) {
                    Result.Companion companion = Result.INSTANCE;
                    qVar.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
                }
                t3 t3Var = B3().f277299g;
                if (t3Var != null) {
                    t3Var.e(true);
                    return;
                }
                return;
            }
            kotlinx.coroutines.q qVar2 = this.f277032h;
            if (qVar2 != null) {
                Result.Companion companion2 = Result.INSTANCE;
                qVar2.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            }
            t3 t3Var2 = B3().f277299g;
            if (t3Var2 != null) {
                t3Var2.e(false);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f277033i = getIntent().getIntExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_TYPE", 0);
        this.f277034m = getIntent().getLongExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_ID", 0L);
        String stringExtra = getIntent().getStringExtra("KEY_LUCKY_MONEY_CHAT_ROOM_USERNAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f277030f = stringExtra;
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_TAG_INFO");
        if (byteArrayExtra != null) {
            k52 k52Var = new k52();
            try {
                k52Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                k52Var = null;
            }
            this.f277029e = k52Var;
        }
        q6 q6Var = this.f277031g;
        ArrayList arrayList = q6Var.f444034g;
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("KEY_WHITE_ROOM_LIST");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>();
        }
        arrayList.addAll(stringArrayListExtra);
        ArrayList arrayList2 = q6Var.f444035h;
        ArrayList<String> stringArrayListExtra2 = getIntent().getStringArrayListExtra("KEY_WHITE_MEMBER_LIST");
        if (stringArrayListExtra2 == null) {
            stringArrayListExtra2 = new ArrayList<>();
        }
        arrayList2.addAll(stringArrayListExtra2);
        s62 s62Var = new s62();
        LinkedList list = s62Var.getList(0);
        ArrayList arrayList3 = q6Var.f444034g;
        list.addAll(arrayList3);
        s62Var.getList(1).addAll(arrayList2);
        s62Var.getList(2).addAll(arrayList3);
        s62Var.getList(2).addAll(arrayList2);
        q6Var.j(s62Var);
        q6Var.f444032e = getIntent().getIntExtra("KEY_WHITE_LIST_MODE", 0);
        StringBuilder sb6 = new StringBuilder("initStartLiveOptions roomId:");
        sb6.append(this.f277030f);
        sb6.append(", visibilityMode:");
        sb6.append(q6Var.f444032e);
        sb6.append("visibilityRoomChooseList:");
        sb6.append(ph5.n0.e0(arrayList3, ";", null, null, 0, null, null, 62, null));
        sb6.append(", visibilityUserChooseList:");
        sb6.append(ph5.n0.e0(arrayList2, ";", null, null, 0, null, null, 62, null));
        sb6.append(",tagInfo:");
        k52 k52Var2 = this.f277029e;
        sb6.append(k52Var2 != null ? Integer.valueOf(k52Var2.getInteger(0)) : null);
        sb6.append('#');
        k52 k52Var3 = this.f277029e;
        sb6.append(k52Var3 != null ? k52Var3.getString(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostPendingUIC", sb6.toString(), null);
        d05.e.launchUI$default(this, null, null, new g4(this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }
}
