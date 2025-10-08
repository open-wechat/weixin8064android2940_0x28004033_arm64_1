package t44;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.uniComments.TextStatusCommentDrawer;
import com.tencent.mm.ui.component.UIComponent;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import oh5.h;

/* loaded from: classes2.dex */
public final class b extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.uniComments.b f361445d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        h.a(a.f361444d);
        new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onBackPressed() {
        /*
            r3 = this;
            com.tencent.mm.plugin.finder.uniComments.b r0 = r3.f361445d
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L17
            com.tencent.mm.plugin.finder.uniComments.TextStatusCommentDrawer r0 = r0.f122424a
            if (r0 == 0) goto L12
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L12
            r0 = r1
            goto L13
        L12:
            r0 = r2
        L13:
            if (r0 != r1) goto L17
            r0 = r1
            goto L18
        L17:
            r0 = r2
        L18:
            if (r0 == 0) goto L26
            com.tencent.mm.plugin.finder.uniComments.b r0 = r3.f361445d
            if (r0 == 0) goto L25
            com.tencent.mm.plugin.finder.uniComments.TextStatusCommentDrawer r0 = r0.f122424a
            if (r0 == 0) goto L25
            r0.h()
        L25:
            return r1
        L26:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: t44.b.onBackPressed():boolean");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        TextStatusCommentDrawer textStatusCommentDrawer;
        TextStatusCommentDrawer textStatusCommentDrawer2;
        com.tencent.mm.plugin.finder.uniComments.b bVar = this.f361445d;
        if (bVar != null && (textStatusCommentDrawer2 = bVar.f122424a) != null) {
            textStatusCommentDrawer2.h();
        }
        com.tencent.mm.plugin.finder.uniComments.b bVar2 = this.f361445d;
        if (bVar2 == null || (textStatusCommentDrawer = bVar2.f122424a) == null) {
            return;
        }
        textStatusCommentDrawer.b();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        TextStatusCommentDrawer textStatusCommentDrawer;
        com.tencent.mm.plugin.finder.uniComments.b bVar = this.f361445d;
        if (bVar == null || (textStatusCommentDrawer = bVar.f122424a) == null) {
            return;
        }
        textStatusCommentDrawer.k(false);
    }
}
