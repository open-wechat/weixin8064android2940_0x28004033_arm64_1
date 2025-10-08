package lk4;

import android.content.res.Resources;
import android.database.DataSetObserver;
import com.tencent.mm.plugin.webview.ui.tools.game.menu.GameMenuView;

/* loaded from: classes6.dex */
public class m extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameMenuView f298602a;

    public m(GameMenuView gameMenuView) {
        this.f298602a = gameMenuView;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() throws Resources.NotFoundException {
        GameMenuView.a(this.f298602a);
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() throws Resources.NotFoundException {
        GameMenuView.a(this.f298602a);
    }
}
