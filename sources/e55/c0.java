package e55;

import android.R;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class c0 extends ActionMode.Callback2 {

    /* renamed from: c, reason: collision with root package name */
    public final boolean f218715c;

    /* renamed from: d, reason: collision with root package name */
    public final int f218716d;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f218718f;

    /* renamed from: a, reason: collision with root package name */
    public final Path f218713a = new Path();

    /* renamed from: b, reason: collision with root package name */
    public final RectF f218714b = new RectF();

    /* renamed from: e, reason: collision with root package name */
    public final Map f218717e = new HashMap();

    public c0(e0 e0Var, int i16) {
        this.f218718f = e0Var;
        boolean z16 = i16 == 0 || (e0Var.f218764x && i16 == 2);
        this.f218715c = z16;
        if (z16) {
            b0 b0VarP = e0Var.p();
            if (b0VarP.f218700d == null) {
                e0Var.w(false);
                b0VarP.d();
                b0VarP.c();
            }
            this.f218716d = Math.max(e0Var.G.getMinimumHeight(), e0Var.H.getMinimumHeight());
            return;
        }
        w wVarK = e0Var.k();
        if (wVarK == null) {
            this.f218716d = 0;
        } else {
            wVarK.b();
            this.f218716d = e0Var.I.getMinimumHeight();
        }
    }

    public final void a(Menu menu) {
        CustomTextView customTextView = this.f218718f.U;
        boolean z16 = (!customTextView.y() || (customTextView.H instanceof PasswordTransformationMethod) || (customTextView.getSelectionStart() == 0 && customTextView.getSelectionEnd() == customTextView.A.length())) ? false : true;
        boolean z17 = menu.findItem(R.id.selectAll) != null;
        if (z16 && !z17) {
            menu.add(0, R.id.selectAll, 8, R.string.selectAll).setShowAsAction(1);
        } else {
            if (z16 || !z17) {
                return;
            }
            menu.removeItem(R.id.selectAll);
        }
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        e0 e0Var = this.f218718f;
        d1 d1VarO = e0Var.o();
        menuItem.getItemId();
        menuItem.getTitle().toString();
        d1VarO.getClass();
        ActionMode.Callback callback = this.f218715c ? e0Var.K : e0Var.L;
        if (callback != null && callback.onActionItemClicked(actionMode, menuItem)) {
            return true;
        }
        if (menuItem.getGroupId() != 16908353) {
            return e0Var.U.b0(menuItem.getItemId());
        }
        if (!(menuItem.getGroupId() == 16908353)) {
            throw new IllegalArgumentException();
        }
        e0Var.o().getClass();
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        ((HashMap) this.f218717e).clear();
        actionMode.setTitle((CharSequence) null);
        actionMode.setSubtitle((CharSequence) null);
        actionMode.setTitleOptionalHint(true);
        e0 e0Var = this.f218718f;
        if (e0Var.U.w()) {
            menu.add(0, R.id.cut, 4, R.string.cut).setAlphabeticShortcut('x').setShowAsAction(2);
        }
        CustomTextView customTextView = e0Var.U;
        if (customTextView.v()) {
            menu.add(0, R.id.copy, 5, R.string.copy).setAlphabeticShortcut('c').setShowAsAction(2);
        }
        if (customTextView.x()) {
            menu.add(0, R.id.paste, 6, R.string.paste).setAlphabeticShortcut('v').setShowAsAction(2);
        }
        a(menu);
        boolean z16 = this.f218715c;
        ActionMode.Callback callback = z16 ? e0Var.K : e0Var.L;
        if (callback != null && !callback.onCreateActionMode(actionMode, menu)) {
            Selection.setSelection((Spannable) customTextView.getText(), customTextView.getSelectionEnd());
            return false;
        }
        if (z16 && !customTextView.hasTransientState()) {
            customTextView.setHasTransientState(true);
        }
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
        e0 e0Var = this.f218718f;
        e0Var.o().getClass();
        e0Var.f218743c = null;
        ActionMode.Callback callback = this.f218715c ? e0Var.K : e0Var.L;
        if (callback != null) {
            callback.onDestroyActionMode(actionMode);
        }
        if (!e0Var.A) {
            CustomTextView customTextView = e0Var.U;
            Selection.setSelection((Spannable) customTextView.getText(), customTextView.getSelectionEnd());
        }
        b0 b0Var = e0Var.f218742b;
        if (b0Var != null) {
            b0Var.c();
        }
        ((HashMap) this.f218717e).clear();
        e0Var.C = false;
    }

    @Override // android.view.ActionMode.Callback2
    public void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        m2.j("cmEdit.Editor", "onGetContentRect mode:" + actionMode + ",view:" + view + ",outRect:" + rect, null);
        e0 e0Var = this.f218718f;
        if (view.equals(e0Var.U)) {
            CustomTextView customTextView = e0Var.U;
            if (customTextView.getLayout() != null) {
                int selectionStart = customTextView.getSelectionStart();
                int selectionEnd = customTextView.getSelectionEnd();
                RectF rectF = this.f218714b;
                int i16 = this.f218716d;
                if (selectionStart != selectionEnd) {
                    Path path = this.f218713a;
                    path.reset();
                    customTextView.getLayout().getSelectionPath(customTextView.getSelectionStart(), customTextView.getSelectionEnd(), path);
                    path.computeBounds(rectF, true);
                    rectF.bottom += i16;
                } else {
                    Layout layout = customTextView.getLayout();
                    int lineForOffset = layout.getLineForOffset(customTextView.getSelectionStart());
                    float fC = e0Var.c(null, layout.getPrimaryHorizontal(customTextView.getSelectionStart()));
                    rectF.set(fC, layout.getLineTop(lineForOffset), fC, layout.getLineBottom(lineForOffset) + i16);
                }
                float compoundPaddingLeft = customTextView.getCompoundPaddingLeft() - customTextView.getScrollX();
                float fX0 = customTextView.x0();
                rect.set((int) Math.floor(rectF.left + compoundPaddingLeft), (int) Math.floor(rectF.top + fX0), (int) Math.ceil(rectF.right + compoundPaddingLeft), (int) Math.ceil(rectF.bottom + fX0));
                return;
            }
        }
        super.onGetContentRect(actionMode, view, rect);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        a(menu);
        boolean z16 = this.f218715c;
        e0 e0Var = this.f218718f;
        ActionMode.Callback callback = z16 ? e0Var.K : e0Var.L;
        if (callback != null) {
            return callback.onPrepareActionMode(actionMode, menu);
        }
        return true;
    }
}
