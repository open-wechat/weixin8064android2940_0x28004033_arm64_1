package e32;

import android.view.View;
import java.util.LinkedList;
import sf2.r1;

/* loaded from: classes2.dex */
public interface c0 {
    void a(boolean z16);

    void b(r1 r1Var, LinkedList linkedList);

    void c();

    l0 getBulletManager();

    e1 getPlayStatusListener();

    View getView();

    void onDetach();

    void setOnAfterPlaySeekListener(di5.a aVar);

    void setReuse(boolean z16);
}
