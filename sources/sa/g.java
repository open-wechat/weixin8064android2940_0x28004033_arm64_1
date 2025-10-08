package sa;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.iid.FirebaseInstanceId;

/* loaded from: classes11.dex */
public final /* synthetic */ class g implements ComponentFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final ComponentFactory f354140a = new g();

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        return new FirebaseInstanceId((na.b) componentContainer.get(na.b.class));
    }
}
