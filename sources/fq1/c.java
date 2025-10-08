package fq1;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dq1.f;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import qy1.d;

/* loaded from: classes8.dex */
public class c implements f {
    public static Field c(c cVar, Class cls, String str) {
        cVar.getClass();
        Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredField", String.class);
        declaredMethod.setAccessible(true);
        return (Field) declaredMethod.invoke(cls, str);
    }

    @Override // dq1.f
    public boolean a(int i16) {
        return (i16 == 29 || i16 == 30) && d();
    }

    @Override // dq1.f
    public boolean b() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            m2.j("MicroMsg.GetTextBeforeCursorFix", "hook start", null);
            InputMethodManager inputMethodManager = (InputMethodManager) a3.f181960a.getSystemService("input_method");
            InputMethodManager.class.getDeclaredMethod("getInputContext", new Class[0]).setAccessible(true);
            Field declaredField = InputMethodManager.class.getDeclaredField("mService");
            declaredField.setAccessible(true);
            try {
                Field declaredField2 = Field.class.getDeclaredField("accessFlags");
                declaredField2.setAccessible(true);
                declaredField2.setInt(declaredField, declaredField.getModifiers() & (-17));
            } catch (Exception e16) {
                m2.e("MicroMsg.GetTextBeforeCursorFix", e16.getMessage(), null);
            }
            Object obj = declaredField.get(inputMethodManager);
            declaredField.set(inputMethodManager, Proxy.newProxyInstance(obj.getClass().getClassLoader(), obj.getClass().getInterfaces(), new b(this, obj)));
            m2.j("MicroMsg.GetTextBeforeCursorFix", "hook succ", null);
            return true;
        } catch (Exception e17) {
            m2.e("MicroMsg.GetTextBeforeCursorFix", "hook fail", null);
            m2.n("MicroMsg.GetTextBeforeCursorFix", e17, "", new Object[0]);
            return false;
        }
    }

    public final boolean d() {
        try {
        } catch (Exception e16) {
            m2.j("MicroMsg.GetTextBeforeCursorFix", "get clicfg_inputconnection_protect error!", null);
            m2.n("MicroMsg.GetTextBeforeCursorFix", e16, "", new Object[0]);
        }
        return x8.O(d.g().j("clicfg_inputconnection_protect", "0", false, true), 0) > 0;
    }
}
