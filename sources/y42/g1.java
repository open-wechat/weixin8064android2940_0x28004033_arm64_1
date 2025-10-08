package y42;

import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;

/* loaded from: classes2.dex */
public final class g1 implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentDrawer f429539d;

    public g1(FinderCommentDrawer finderCommentDrawer) {
        this.f429539d = finderCommentDrawer;
    }

    @Override // w65.d
    public void a(float f16) {
    }

    @Override // w65.d
    public void b() {
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        FinderCommentEditText editText;
        FinderCommentDrawer finderCommentDrawer = this.f429539d;
        FinderCommentFooter footer = finderCommentDrawer.getFooter();
        if (footer != null && (editText = footer.getEditText()) != null) {
            editText.requestFocus();
        }
        finderCommentDrawer.postDelayed(new f1(finderCommentDrawer), 800L);
        finderCommentDrawer.t(this);
    }
}
