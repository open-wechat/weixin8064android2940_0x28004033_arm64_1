package androidx.appcompat.widget;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes12.dex */
public class y1 implements View.OnKeyListener {

    /* renamed from: d */
    public final /* synthetic */ SearchView f5599d;

    public y1(SearchView searchView) {
        this.f5599d = searchView;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SearchView searchView = this.f5599d;
        if (searchView.f5298t1 == null) {
            return false;
        }
        SearchView.SearchAutoComplete searchAutoComplete = searchView.f5300v;
        if (!searchAutoComplete.isPopupShowing() || searchAutoComplete.getListSelection() == -1) {
            if ((TextUtils.getTrimmedLength(searchAutoComplete.getText()) == 0) || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i16 != 66) {
                return false;
            }
            view.cancelLongPress();
            searchView.m(0, null, searchAutoComplete.getText().toString());
            return true;
        }
        if (searchView.f5298t1 == null || searchView.V == null || keyEvent.getAction() != 0 || !keyEvent.hasNoModifiers()) {
            return false;
        }
        if (i16 == 66 || i16 == 84 || i16 == 61) {
            searchView.o(searchAutoComplete.getListSelection(), 0, null);
        } else {
            if (i16 != 21 && i16 != 22) {
                if (i16 != 19) {
                    return false;
                }
                searchAutoComplete.getListSelection();
                return false;
            }
            searchAutoComplete.setSelection(i16 == 21 ? 0 : searchAutoComplete.length());
            searchAutoComplete.setListSelection(0);
            searchAutoComplete.clearListSelection();
            Method method = SearchView.f5290y1.f5398c;
            if (method != null) {
                try {
                    method.invoke(searchAutoComplete, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
        return true;
    }
}
