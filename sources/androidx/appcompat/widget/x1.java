package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class x1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SearchView f5594d;

    public x1(SearchView searchView) {
        this.f5594d = searchView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SearchView searchView = this.f5594d;
        ImageView imageView = searchView.f5309z;
        SearchView.SearchAutoComplete searchAutoComplete = searchView.f5300v;
        if (view == imageView) {
            searchView.y(false);
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
            View.OnClickListener onClickListener = searchView.S;
            if (onClickListener != null) {
                onClickListener.onClick(searchView);
                return;
            }
            return;
        }
        if (view == searchView.B) {
            searchView.n();
            return;
        }
        if (view == searchView.A) {
            searchView.s();
            return;
        }
        if (view != searchView.C) {
            if (view == searchAutoComplete) {
                c2 c2Var = SearchView.f5290y1;
                Method method = c2Var.f5396a;
                if (method != null) {
                    try {
                        method.invoke(searchAutoComplete, new Object[0]);
                    } catch (Exception unused) {
                    }
                }
                Method method2 = c2Var.f5397b;
                if (method2 != null) {
                    method2.invoke(searchAutoComplete, new Object[0]);
                    return;
                }
                return;
            }
            return;
        }
        SearchableInfo searchableInfo = searchView.f5298t1;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                Intent intent = new Intent(searchView.N);
                ComponentName searchActivity = searchableInfo.getSearchActivity();
                intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                Context context = searchView.getContext();
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "androidx/appcompat/widget/SearchView", "onVoiceClicked", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "androidx/appcompat/widget/SearchView", "onVoiceClicked", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            }
            if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                Intent intentL = searchView.l(searchView.P, searchableInfo);
                Context context2 = searchView.getContext();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intentL);
                Collections.reverse(arrayList2);
                ie0.a.d(context2, arrayList2.toArray(), "androidx/appcompat/widget/SearchView", "onVoiceClicked", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context2, "androidx/appcompat/widget/SearchView", "onVoiceClicked", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        } catch (ActivityNotFoundException | Exception unused2) {
        }
    }
}
