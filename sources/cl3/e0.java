package cl3;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerChatroomDebugUI;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerChatroomDebugUI f24800d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(RepairerChatroomDebugUI repairerChatroomDebugUI) {
        super(0);
        this.f24800d = repairerChatroomDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f24800d.findViewById(R.id.root_view);
        int i16 = R.id.cj6;
        Button button = (Button) q5.b.a(viewFindViewById, R.id.cj6);
        if (button != null) {
            i16 = R.id.gcf;
            Button button2 = (Button) q5.b.a(viewFindViewById, R.id.gcf);
            if (button2 != null) {
                i16 = R.id.gqw;
                Button button3 = (Button) q5.b.a(viewFindViewById, R.id.gqw);
                if (button3 != null) {
                    LinearLayout linearLayout = (LinearLayout) viewFindViewById;
                    i16 = R.id.os5;
                    Button button4 = (Button) q5.b.a(viewFindViewById, R.id.os5);
                    if (button4 != null) {
                        return new dl3.a(linearLayout, button, button2, button3, linearLayout, button4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
